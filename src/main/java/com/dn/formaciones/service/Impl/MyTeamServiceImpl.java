package com.dn.formaciones.service.Impl;

import com.dn.formaciones.component.FileExtractor;
import com.dn.formaciones.component.FileExtractorMyTeam;
import com.dn.formaciones.dto.MyTeamDto;
import com.dn.formaciones.dto.MyTeamUploadExcelDto;
import com.dn.formaciones.model.MyTeamEntity;
import com.dn.formaciones.repository.IMyTeamRepository;
import com.dn.formaciones.service.IMyTeamService;
import com.dn.formaciones.validators.MyTeamValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MyTeamServiceImpl implements IMyTeamService {

    private final IMyTeamRepository myTeamRepository;
    private final MyTeamValidator myTeamValidator;
    private final FileExtractorMyTeam extractorMyTeam;

    @Override
    @Transactional
    public void uploadExcel(MyTeamUploadExcelDto dto) {
        // 1. Validar archivo
        myTeamValidator.validateExcelFile(dto);

        // 2. Extraer datos del Excel
        List<String> emailsExcel = extractorMyTeam.extract(dto.getFile());

        // 3. Procesar y guardar datos
        processAndSaveTeamData(emailsExcel);
    }

    @Override
    public List<MyTeamDto> findAll() {
        List<MyTeamDto> myTeamDtos = new ArrayList<>();
        List<MyTeamEntity> entities = myTeamRepository.findAll();
        // Convertir entidades a DTOs
        entities.forEach(e->
        {
            MyTeamDto myTeamDto= MyTeamDto.builder()
                    .id(e.getId())
                    .email(e.getEmail())
                    .flagIsWorker(e.getFlagIsWorker())
                    .build();
            myTeamDtos.add(myTeamDto);
        });
        return myTeamDtos;
    }

    @Override
    public Page<MyTeamDto> findAllPaginated(Pageable pageable) {
        Page<MyTeamEntity> entities = myTeamRepository.findAll(pageable);

        // Mapear cada entidad a DTO con map()
        return entities.map(e -> MyTeamDto.builder()
                .id(e.getId())
                .email(e.getEmail())
                .flagIsWorker(e.getFlagIsWorker())
                .build());
    }



    /**
     * Procesa y guarda los datos del equipo, actualizando el estado de los colaboradores
     */
    private void processAndSaveTeamData(List<String> emailsExcel) {
        // 1. Insertar nuevos colaboradores
        insertNewTeamMembers(emailsExcel);

        // 2. Actualizar el estado de los colaboradores que ya no están en el Excel
        updateInactiveTeamMembers(emailsExcel);
    }

    /**
     * Inserta nuevos miembros del equipo que no existan en la base de datos
     */
    private void insertNewTeamMembers(List<String> emailsExcel) {
        int nuevosRegistros = 0;

        for (String email : emailsExcel) {
            Optional<MyTeamEntity> teamEntityExistente = myTeamRepository.findByEmail(email);

            if (teamEntityExistente.isPresent()) {
                MyTeamEntity colaborador = teamEntityExistente.get();
                // Si existe pero está inactivo, lo activamos
                if (!colaborador.getFlagIsWorker()) {
                    colaborador.setFlagIsWorker(true);
                    myTeamRepository.save(colaborador);
                    log.info("Reactivando colaborador con email: {}", email);
                } else {
                    log.info("El colaborador con email {} ya existe en la base de datos", email);
                }
            } else {
                // Crear nuevo colaborador
                MyTeamEntity nuevoColaborador = new MyTeamEntity();
                nuevoColaborador.setEmail(email);
                nuevoColaborador.setFlagIsWorker(true);

                myTeamRepository.save(nuevoColaborador);
                nuevosRegistros++;
                log.info("Nuevo colaborador añadido: {}", email);
            }
        }

        log.info("Total de nuevos colaboradores añadidos: {}", nuevosRegistros);
    }

    /**
     * Actualiza el estado de los colaboradores que ya no están en el Excel a inactivo
     */
    private void updateInactiveTeamMembers(List<String> emailsExcel) {
        List<MyTeamEntity> todosColaboradores = myTeamRepository.findAll();
        int desactivados = 0;

        for (MyTeamEntity colaborador : todosColaboradores) {
            if (!emailsExcel.contains(colaborador.getEmail()) && colaborador.getFlagIsWorker()) {
                colaborador.setFlagIsWorker(false);
                myTeamRepository.save(colaborador);
                desactivados++;
                log.info("Colaborador desactivado: {}", colaborador.getEmail());
            }
        }

        log.info("Total de colaboradores desactivados: {}", desactivados);
    }

}