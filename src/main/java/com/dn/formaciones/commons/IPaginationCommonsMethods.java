package com.dn.formaciones.commons;

import jakarta.persistence.Tuple;
import org.springframework.data.domain.PageImpl;

public interface IPaginationCommonsMethods<T> {

    PageImpl<T> getPagination(PaginationModel paginationModel);

    String getPaginationStringQuery();

    String getPaginationStringQueryCount();

    T fillPaginationDataToResponseDto(Tuple row);

}
