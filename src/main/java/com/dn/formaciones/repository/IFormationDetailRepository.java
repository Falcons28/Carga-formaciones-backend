package com.dn.formaciones.repository;

import com.dn.formaciones.model.FormationDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IFormationDetailRepository extends JpaRepository<FormationDetailEntity,Long> {
}
