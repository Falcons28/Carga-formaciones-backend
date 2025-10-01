package com.dn.formaciones.mapper;

import com.dn.formaciones.commons.DurationUtils;
import com.dn.formaciones.dto.FormationDetailExtractDto;
import com.dn.formaciones.dto.FormationDto;
import com.dn.formaciones.dto.FormationExtractDto;
import com.dn.formaciones.model.FormationDetailEntity;
import com.dn.formaciones.model.FormationEntity;
import com.dn.formaciones.model.FormationLogEntity;
import com.dn.formaciones.model.MyTeamEntity;
import org.springframework.stereotype.Component;

@Component
public class FormationMapper {

    public FormationEntity toFormationEntity(FormationDto dto, FormationExtractDto extractDto, int durationMin) {
        return FormationEntity.builder()
                .title(dto.getTitle())
                .titleFile(extractDto.getTitle())
                .coach(dto.getCoach())
                .dateInit(extractDto.getDateInit())
                .dateEnd(extractDto.getDateEnd())
                .durationMin(durationMin)
                // mapear
                .provider(dto.getProvider())
                .province(dto.getProvince())
                .formationType(dto.getFormationType())
                .modality(dto.getModality())
                .description(dto.getDescription())
                .objective(dto.getObjective())
                .duration(dto.getDuration())
                .trainerEmail(dto.getTrainerEmail())
                .trainerFirstName(dto.getTrainerFirstName())
                .trainerLastName(dto.getTrainerLastName())
                .build();
    }


    public FormationDetailEntity toFormationDetailEntity(FormationDetailExtractDto detailDto, FormationEntity formation, MyTeamEntity team) {
        return FormationDetailEntity.builder()
                .formation(formation)
                .fullName(detailDto.getFullName())
                .team(team)
                .durationMinParticipation(DurationUtils.toMinutes(detailDto.getDuration()))
                .build();
    }

    public FormationLogEntity toFormationLogEntity(FormationDetailExtractDto detailDto, FormationEntity formation) {
        return FormationLogEntity.builder()
                .formation(formation)
                .fullName(detailDto.getFullName())
                .email(detailDto.getEmail())
                .durationMinParticipation(DurationUtils.toMinutes(detailDto.getDuration()))
                .build();
    }
}
