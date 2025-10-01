package com.dn.formaciones.repository;

import com.dn.formaciones.model.ParameterEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IParameterRepository extends JpaRepository<ParameterEntity, Long> {

    Optional<ParameterEntity> findByCodeAndActiveTrue(String code);
}
