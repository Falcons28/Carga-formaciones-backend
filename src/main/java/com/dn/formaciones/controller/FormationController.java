package com.dn.formaciones.controller;

import com.dn.formaciones.dto.FormationDetailExtractDto;
import com.dn.formaciones.dto.FormationDto;
import com.dn.formaciones.dto.MyTeamUploadExcelDto;
import com.dn.formaciones.service.IFormationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("api/v1/formations")
@RequiredArgsConstructor
@CrossOrigin(value = "*")
public class FormationController {

    private final IFormationService iFormationService;

    @PostMapping(value = "/save",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> saveFull(
           @Valid @ModelAttribute FormationDto dto){
        iFormationService.saveFull(dto);
        return new ResponseEntity<>(HttpStatus.CREATED) ;
    }
}
