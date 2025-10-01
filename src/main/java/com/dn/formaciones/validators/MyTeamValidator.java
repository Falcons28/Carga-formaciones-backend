package com.dn.formaciones.validators;

import com.dn.formaciones.dto.MyTeamUploadExcelDto;
import com.dn.formaciones.exception.BadRequestException;
import org.springframework.stereotype.Component;

@Component
public class MyTeamValidator {

    private static final String EXCEL_TYPE_XLSX = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
    private static final String EXCEL_TYPE_XLS = "application/vnd.ms-excel";

    long maxFileSize = 5 * 1024 * 1024; // 5 MB

    public void validateExcelFile(MyTeamUploadExcelDto dto){

        //Validar archivo vacio
        if(dto.getFile()==null || dto.getFile().isEmpty()){
            throw new BadRequestException("El archivo no puede estar vacio");
        }

        //Validar tipo archivo
        if (!dto.getFile().getContentType().equals(EXCEL_TYPE_XLSX)
                && !dto.getFile().getContentType().equals(EXCEL_TYPE_XLS)) {
            throw new BadRequestException("El archivo debe ser un documento Excel (.xls o .xlsx)");
        }

        //Valiar el tamaño del archivo
        if (dto.getFile().getSize() > maxFileSize) {
            throw new BadRequestException("El tamaño del archivo no debe exceder los 5 MB");
        }
    }

}
