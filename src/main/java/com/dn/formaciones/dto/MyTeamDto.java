package com.dn.formaciones.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MyTeamDto {

    private Long id;
    private String email;
    private Boolean flagIsWorker;
}
