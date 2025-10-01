package com.dn.formaciones.service.Impl;

import com.dn.formaciones.commons.DurationUtils;
import com.dn.formaciones.component.FileExtractorFormation;
import com.dn.formaciones.component.FormationDurationCalculator;
import com.dn.formaciones.dto.FormationDetailExtractDto;
import com.dn.formaciones.dto.FormationDto;
import com.dn.formaciones.dto.FormationExtractDto;
import com.dn.formaciones.exception.BadRequestException;
import com.dn.formaciones.mapper.FormationMapper;
import com.dn.formaciones.model.FormationDetailEntity;
import com.dn.formaciones.model.FormationEntity;
import com.dn.formaciones.model.FormationLogEntity;
import com.dn.formaciones.model.MyTeamEntity;
import com.dn.formaciones.repository.*;
import com.dn.formaciones.service.IFormationService;
import com.dn.formaciones.validators.FormationValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class FormationServiceImpl implements IFormationService {

    private final FormationValidator formationValidator;
    private final IFormationRepository formationRepository;
    private final IFormationLogRepository formationLogRepository;
    private final IFormationDetailRepository formationDetailRepository;
    private final IMyTeamRepository myTeamRepository;
    private final FileExtractorFormation formationExtractor;
    private final FormationMapper formationMapper;
    private final FormationDurationCalculator formationDurationCalculator;


    @Transactional
    @Override
    public void saveFull(FormationDto dto) {
        // 1. Validar archivo
        formationValidator.validateCsvFile(dto);

        // 2. Extraer todos los datos del archivo (encabezado y participantes)
        FormationExtractDto formationExtractDto = formationExtractor.extract(dto.getFile());

        // 3. Validar la data extraída
        formationValidator.validateExtractedData(formationExtractDto.getDataExtracted());

        // 4. Procesamos la data limpia
        saveAll(dto, formationExtractDto);
    }

    private void saveAll(FormationDto dto ,FormationExtractDto formationExtractDto) {

        // Lista de participantes extraídos
        List<FormationDetailExtractDto> dataExtracted = formationExtractDto.getDataExtracted();

        // 1. Identificar el participante organizador
        Optional<FormationDetailExtractDto> organizador = dataExtracted.stream()
                .filter(e -> e.getRol() != null && e.getRol().equalsIgnoreCase("Organizador"))
                .findFirst();

        if (organizador.isEmpty()) {
            throw new BadRequestException("Organizador no encontrado en la lista de participantes");
        }

        // 2. Definir duración final (viene del front manualmente)
        int duracionFinal = dto.getDuration() != null ? dto.getDuration() : 0;

        // 3. Calcular fecha fin con base en la hora de inicio del Excel + duración manual
        var dateInit = formationExtractDto.getDateInit();
        var dateEnd = duracionFinal > 0 ? dateInit.plusMinutes(duracionFinal) : formationExtractDto.getDateEnd();

        // 4. Guardar la formación principal
        FormationEntity formation = formationMapper.toFormationEntity(dto, formationExtractDto, duracionFinal);
        formation.setDateEnd(dateEnd); // ⚡ sobrescribimos la fecha fin
        formation.setDateInit(dateInit); // por claridad, dejamos explícito el inicio también

        FormationEntity savedFormation = formationRepository.save(formation);

        // 5. Traer los correos de la tabla MyTeam
        List<String> correosMyTeam = myTeamRepository.findAllEmails();

        // 6. Mapear y guardar los detalles
        List<FormationDetailEntity> listFormationsPeruvians = new ArrayList<>();
        List<FormationLogEntity> listFormationsNoPeruvians = new ArrayList<>();
        for (FormationDetailExtractDto detailDto : dataExtracted) {
            Boolean flagIsPeruvian = correosMyTeam.contains(detailDto.getEmail());
            if (flagIsPeruvian) {
                MyTeamEntity teamFinded = myTeamRepository.findByEmail(detailDto.getEmail())
                        .orElseThrow(() -> new BadRequestException("Error inesperado, no se encontró el email en MyTeam: " + detailDto.getEmail()));
                FormationDetailEntity detailEntity  = formationMapper.toFormationDetailEntity(detailDto,savedFormation,teamFinded);
                listFormationsPeruvians.add(detailEntity);
            } else {
                FormationLogEntity formationLogEntity = formationMapper.toFormationLogEntity(detailDto,savedFormation);
                listFormationsNoPeruvians.add(formationLogEntity);
            }
        }
        formationDetailRepository.saveAll(listFormationsPeruvians);
        formationLogRepository.saveAll(listFormationsNoPeruvians);
    }




}
