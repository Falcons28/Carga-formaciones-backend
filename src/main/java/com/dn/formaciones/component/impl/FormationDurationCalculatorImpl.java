package com.dn.formaciones.component.impl;

import com.dn.formaciones.commons.DurationUtils;
import com.dn.formaciones.component.FormationDurationCalculator;
import com.dn.formaciones.dto.FormationDetailExtractDto;
import com.dn.formaciones.exception.BadRequestException;
import com.dn.formaciones.repository.IParameterRepository;
import com.dn.formaciones.utils.Constants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FormationDurationCalculatorImpl implements FormationDurationCalculator {

//    private final IParameterRepository parameterRepository;
//
//    @Override
//    public int computeFinalDuration(List<FormationDetailExtractDto> dataExtracted, FormationDetailExtractDto organizador) {
//        int minimoMinutos = Integer.parseInt(
//                parameterRepository.findByCodeAndActiveTrue(Constants.PAR_MIN_CAL_DURATION)
//                        .orElseThrow(() -> new BadRequestException("No se encontró el parámetro PR-001"))
//                        .getValuePar()
//        );
//
//        int limiteMinutos = Integer.parseInt(
//                parameterRepository.findByCodeAndActiveTrue(Constants.PAR_MAX_CAL_DURATION)
//                        .orElseThrow(() -> new BadRequestException("No se encontró el parámetro PR-002"))
//                        .getValuePar()
//        );
//
//        int duracionOrganizador = DurationUtils.toMinutes(organizador.getDuration());
//
//        if (duracionOrganizador >= minimoMinutos && duracionOrganizador <= limiteMinutos) {
//            return duracionOrganizador;
//        }
//
//        return (int) dataExtracted.stream()
//                .mapToInt(d -> DurationUtils.toMinutes(d.getDuration()))
//                .filter(min -> min >= minimoMinutos && min <= limiteMinutos)
//                .average()
//                .orElse(limiteMinutos);
//    }
}
