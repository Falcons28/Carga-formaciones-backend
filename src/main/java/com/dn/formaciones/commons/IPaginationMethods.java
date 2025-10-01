package com.dn.formaciones.commons;

import org.springframework.data.domain.PageImpl;

public interface IPaginationMethods<T> {

    PageImpl<T> getPagination(PaginationModel paginationModel);

}
