package com.dn.formaciones.commons;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PropertyColumnMapper {

    private String propertyDto;
    private String columnName;
    private String operatorCustom;
    private String typeClass;

}
