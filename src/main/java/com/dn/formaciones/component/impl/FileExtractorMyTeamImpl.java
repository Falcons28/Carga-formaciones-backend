package com.dn.formaciones.component.impl;

import com.dn.formaciones.component.FileExtractor;
import com.dn.formaciones.component.FileExtractorMyTeam;
import com.dn.formaciones.exception.BadRequestException;
import com.dn.formaciones.exception.InternalServerErrorException;
import com.dn.formaciones.utils.ExcelUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
public class FileExtractorMyTeamImpl implements FileExtractorMyTeam {

    @Override
    public List<String> extract(MultipartFile file) {
        List<String> emailsExcel = new ArrayList<>();

        try (InputStream inputStream = file.getInputStream();
             Workbook workbook = WorkbookFactory.create(inputStream)) {

            Sheet sheet = workbook.getSheetAt(0); // Leer la primera hoja
            boolean primeraFila = true;

            for (Row row : sheet) {
                if (primeraFila) { // Saltar cabecera
                    primeraFila = false;
                    continue;
                }

                if (row.getCell(0) != null) {
                    String email = ExcelUtils.getCellValueAsString(row.getCell(0));
                    if (email != null && !email.isEmpty()) {
                        emailsExcel.add(email);
                    }
                }
            }

            log.info("Total de emails extraídos del Excel: {}", emailsExcel.size());

        } catch (IOException e) {
            log.error("Error al procesar el archivo Excel: {}", e.getMessage(), e);
            throw new InternalServerErrorException("Error al procesar el archivo Excel: " + e.getMessage());
        }

        if (emailsExcel.isEmpty()) {
            throw new BadRequestException("No se encontraron correos electrónicos en el archivo Excel");
        }

        return emailsExcel;
    }



}
