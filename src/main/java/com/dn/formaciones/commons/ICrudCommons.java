package com.dn.formaciones.commons;

public interface ICrudCommons<T, ID> {

  T save(T entity);

  T update(ID id, T entity);

  T findById(ID id);

  void delete(ID id);
}
