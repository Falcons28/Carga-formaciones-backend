package com.dn.formaciones.service;

import com.dn.formaciones.dto.MyTeamDto;
import com.dn.formaciones.dto.MyTeamUploadExcelDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IMyTeamService {


    void uploadExcel (MyTeamUploadExcelDto dto);


    List<MyTeamDto> findAll();

    Page<MyTeamDto> findAllPaginated(Pageable pageable);

}
