package com.dn.formaciones.validators;

import com.dn.formaciones.commons.DurationUtils;
import com.dn.formaciones.dto.FormationDetailExtractDto;
import com.dn.formaciones.dto.FormationDto;
import com.dn.formaciones.exception.BadRequestException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FormationValidator {

    private static final String CSV_TYPE = "text/csv";    private static final String EXCEL_TYPE_XLS = "application/vnd.ms-excel";
    private static final String CSV_TYPE_ALT1 = "application/csv";
    private static final String CSV_TYPE_ALT2 = "application/vnd.ms-excel"; // A veces se usa para CSV también

    long maxFileSize = 5 * 1024 * 1024; // 5 MB

    public void validateCsvFile(FormationDto dto){

        //Validar archivo vacio
        if(dto.getFile()==null || dto.getFile().isEmpty()){
            throw new BadRequestException("El archivo no puede estar vacio");
        }

        //Validar tipo archivo
        if (!dto.getFile().getContentType().equals(CSV_TYPE) &&
            !dto.getFile().getContentType().equals(CSV_TYPE_ALT1) &&
            !dto.getFile().getContentType().equals(CSV_TYPE_ALT2)
        ) {
            throw new BadRequestException("El archivo debe ser un documento CSV (.csv)");
        }

        //Valiar el tamaño del archivo
        if (dto.getFile().getSize() > maxFileSize) {
            throw new BadRequestException("El tamaño del archivo no debe exceder los 5 MB");
        }
    }

    public void validateExtractedData(List<FormationDetailExtractDto> formationDetailExtractDtos) {
        StringBuilder errores = new StringBuilder();

        for (FormationDetailExtractDto e : formationDetailExtractDtos) {

            // --- Validar nombre ---
            if (e.getFullName() == null || e.getFullName().isBlank()) {
                errores.append("Línea ").append(e.getIndexRowCsv())
                        .append(": El nombre está vacío.\n");
            }
            /*else if (!e.getFullName().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñÜü]+(\\s+[A-Za-zÁÉÍÓÚáéíóúÑñÜü]+)*,\\s+[A-Za-zÁÉÍÓÚáéíóúÑñÜü]+(\\s+[A-Za-zÁÉÍÓÚáéíóúÑñÜü]+)*$")) {
                errores.append("Línea ").append(e.getIndexRowCsv())
                        .append(": El nombre no cumple el formato 'Apellidos, Nombres' (valor: '")
                        .append(e.getFullName()).append("').\n");
            }*/

            // --- Validar duración ---
            if (e.getDuration() == null || e.getDuration().isBlank()) {
                errores.append("Línea ").append(e.getIndexRowCsv()).append(": La duración está vacía.\n");
            } else if (!DurationUtils.isValidFormat(e.getDuration())) {
                errores.append("Línea ").append(e.getIndexRowCsv()).append(": Formato de duración inválido (valor: '")
                        .append(e.getDuration()).append("'). Debe ser algo como '1 h 18 min 11 s'.\n");
            } else {
                try {
                    int minutos = DurationUtils.toMinutes(e.getDuration());
                    if (minutos < 0) {
                        errores.append("Línea ").append(e.getIndexRowCsv()).append(": La duración es negativa.\n");
                    }
                } catch (Exception ex) {
                    errores.append("Línea ").append(e.getIndexRowCsv()).append(": Error al procesar duración (valor: '")
                            .append(e.getDuration()).append("').\n");
                }
            }

            // --- Validar email ---
            if (e.getEmail() == null || e.getEmail().isBlank()) {
                errores.append("Línea ").append(e.getIndexRowCsv()).append(": El correo está vacío.\n");
            } else if (!e.getEmail().contains("@")) {
                errores.append("Línea ").append(e.getIndexRowCsv()).append(": El correo no es válido (valor: '")
                        .append(e.getEmail()).append("').\n");
            }

            // --- Validar rol ---
            if (e.getRol() == null || e.getRol().isBlank()) {
                errores.append("Línea ").append(e.getIndexRowCsv()).append(": El rol está vacío.\n");
            }
        }

        if (errores.length() > 0) {
            throw new BadRequestException("Se encontraron errores en el archivo:\n" + errores);
        }
    }


}
