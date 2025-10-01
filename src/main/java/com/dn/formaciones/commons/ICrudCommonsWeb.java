package com.dn.formaciones.commons;

public interface ICrudCommonsWeb<T, ID> {

    public T saveDto(T entity);

    public T updateDto(ID id, T entity);

    public T findByIdDto(ID id);

    public T deleteDto(ID id);

}
