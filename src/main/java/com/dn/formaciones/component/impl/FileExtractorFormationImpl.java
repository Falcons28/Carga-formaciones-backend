package com.dn.formaciones.component.impl;

import com.dn.formaciones.component.FileExtractorFormation;
import com.dn.formaciones.dto.FormationDetailExtractDto;
import com.dn.formaciones.dto.FormationExtractDto;
import com.dn.formaciones.exception.BadRequestException;
import com.dn.formaciones.exception.InternalServerErrorException;
import com.dn.formaciones.utils.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
public class FileExtractorFormationImpl implements FileExtractorFormation {

    @Override
    public FormationExtractDto extract(MultipartFile file) {
        String title = null;
        LocalDateTime dateInit = null;
        LocalDateTime dateEnd = null;
        List<FormationDetailExtractDto> dataList = new ArrayList<>();

        try (InputStream inputStream = file.getInputStream();
             // abrir en UTF-16
             InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_16)) {

            // Crear formato CSV con tabulador como delimitador
            CSVFormat csvFormat = CSVFormat.DEFAULT
                    .builder()
                    .setDelimiter('\t')   // separador tabulador
                    .setTrim(true)
                    .build();

            // Parsear el CSV
            try (CSVParser csvParser = csvFormat.parse(reader)) {
                boolean dentroResumen = false;
                boolean dentroParticipantes = false;

                for (CSVRecord record : csvParser) {
                    String firstColumn = record.get(0).trim();

                    // --- Sección 1: Resumen ---
                    if (!dentroResumen && firstColumn.startsWith("1. Resumen")) {
                        dentroResumen = true;
                        continue;
                    }

                    if (dentroResumen && firstColumn.startsWith("2. Participantes")) {
                        dentroResumen = false; // Fin de la sección resumen
                        dentroParticipantes = true; // Inicio de sección participantes
                        continue;
                    }

                    // Procesamiento del resumen
                    if (dentroResumen && record.size() >= 2) {
                        String value = record.get(1).trim();

                        if (firstColumn.startsWith("Título de la reunión")) {
                            title = value;
                        } else if (firstColumn.startsWith("Hora de inicio")) {
                            dateInit = DateUtils.parseFechaHora(value);
                        } else if (firstColumn.startsWith("Hora de finalización")) {
                            dateEnd = DateUtils.parseFechaHora(value);
                        }
                    }

                    // --- Sección 2: Participantes ---
                    // --- Cortar si llegamos a actividades ---
                    if (dentroParticipantes && firstColumn.startsWith("3. Actividades")) {
                        break;
                    }

                    // --- Saltar la cabecera de participantes ---
                    if (dentroParticipantes && record.get(0).equalsIgnoreCase("Nombre")) {
                        continue;
                    }

                    // --- Procesar fila de participante ---
                    if (dentroParticipantes && record.size() >= 7) {
                        FormationDetailExtractDto dtoDetail = FormationDetailExtractDto.builder()
                                .indexRowCsv(record.getRecordNumber())
                                .fullName(record.get(0))
                                .duration(record.get(3))
                                .email(record.get(4)) // puedes usar record.get(5) si prefieres UPN
                                .rol(record.get(6))
                                .build();
                        dataList.add(dtoDetail);
                        log.info("Participante extraído -> {}", dtoDetail);
                    }
                }

                log.info("Total participantes extraídos: {}", dataList.size());
            }

        } catch (Exception e) {
            log.error("Error procesando archivo CSV: {}", e.getMessage(), e);
            throw new InternalServerErrorException("Error procesando archivo CSV");
        }

        // Validar que tengamos los datos mínimos necesarios
        if (title == null || dateInit == null || dateEnd == null) {
            throw new BadRequestException("No se pudieron extraer título y fechas de inicio/fin");
        }

        // Crear el DTO con todos los datos extraídos
        return FormationExtractDto.builder()
                .title(title)
                .dateInit(dateInit)
                .dateEnd(dateEnd)
                .dataExtracted(dataList)
                .build();
    }


}
