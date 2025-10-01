package com.dn.formaciones.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FormationDetailExtractDto {
    private Long indexRowCsv;
    private String fullName;
    private String duration;
    private String email;
    private String rol;
}
