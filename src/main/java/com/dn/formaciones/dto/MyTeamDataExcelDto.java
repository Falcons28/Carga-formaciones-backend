package com.dn.formaciones.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MyTeamDataExcelDto {
    private String codigo;
    private String nombres;
    private String correo;
}
