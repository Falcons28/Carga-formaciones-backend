package com.dn.formaciones.controller;


import com.dn.formaciones.dto.MyTeamDto;
import com.dn.formaciones.dto.MyTeamUploadExcelDto;
import com.dn.formaciones.service.IMyTeamService;
import com.dn.formaciones.utils.PaginationDefaultsUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/teams")
@Slf4j
@RequiredArgsConstructor
@CrossOrigin("*")
public class MyTeamController {

    private final IMyTeamService teamService;
    private final PaginationDefaultsUtils paginationDefaults;

    @PostMapping(value = "/upload",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public void uploadExcel(@ModelAttribute MyTeamUploadExcelDto dto){
        teamService.uploadExcel(dto);

        log.info("Team: {}", dto.getTeam());
        log.info("File Name: {}", dto.getFile().getOriginalFilename());
        log.info("File Size: {}", dto.getFile().getSize());
    }

    @GetMapping
    public ResponseEntity<List<MyTeamDto>> findAll(){
        List<MyTeamDto> list = teamService.findAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/paginated")
    public ResponseEntity<Page<MyTeamDto>> findAllPaginated(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    ) {
        int finalPage = (page != null) ? page : paginationDefaults.getDefaultPage();
        int finalSize = (size != null) ? size : paginationDefaults.getDefaultSize();

        Pageable pageable = PageRequest.of(finalPage, finalSize);
        Page<MyTeamDto> result = teamService.findAllPaginated(pageable);
        return ResponseEntity.ok(result);
    }


}
