package com.dn.formaciones.service;

import com.dn.formaciones.dto.FormationDetailExtractDto;
import com.dn.formaciones.dto.FormationDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IFormationService {

    void saveFull(FormationDto dto);

}
