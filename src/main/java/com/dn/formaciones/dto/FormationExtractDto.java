package com.dn.formaciones.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FormationExtractDto {
    private String title;
    private LocalDateTime dateInit;
    private LocalDateTime dateEnd;
    private List<FormationDetailExtractDto> dataExtracted;
    
    public FormationExtractDto(String title, LocalDateTime dateInit, LocalDateTime dateEnd) {
        this.title = title;
        this.dateInit = dateInit;
        this.dateEnd = dateEnd;
    }
}
