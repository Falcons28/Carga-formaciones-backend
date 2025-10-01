package com.dn.formaciones.repository;

import com.dn.formaciones.model.FormationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IFormationRepository extends JpaRepository<FormationEntity, Long> {

}
