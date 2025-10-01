package com.dn.formaciones.mapper;

import com.dn.formaciones.dto.MyTeamDto;
import com.dn.formaciones.model.MyTeamEntity;

public class MyTeamMapper {

    //Pasar de Entity a DTO y viceversa
    MyTeamDto toDto(MyTeamEntity entity){
        return MyTeamDto.builder()
                .id(entity.getId())
                .email(entity.getEmail())
                .flagIsWorker(entity.getFlagIsWorker())
                .build();
    }
}
