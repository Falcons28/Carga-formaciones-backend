package com.dn.formaciones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FormationDto {
    
    private String title;

    @NotNull(message = "El organizador es obligatorio")
    private String coach;


    private MultipartFile file;

    //Campos nuevos

    private String provider;
    private String province;
    private String formationType;
    private String modality;
    private String description;
    private String objective;
    private Integer duration;
    private String trainerEmail;
    private String trainerFirstName;
    private String trainerLastName;
}
