package com.dn.formaciones.commons;

import org.springframework.data.domain.PageImpl;

public interface IPaginationCommons<T> extends IPaginationCommonsMethods<T> {

    public PageImpl<T> getPagination(PaginationModel paginationModel);

}
