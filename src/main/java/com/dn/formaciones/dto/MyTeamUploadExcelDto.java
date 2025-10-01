package com.dn.formaciones.dto;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MyTeamUploadExcelDto {

    private String team;
    private MultipartFile file;
}
