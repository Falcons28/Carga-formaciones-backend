package com.dn.formaciones.repository;

import com.dn.formaciones.model.FormationLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IFormationLogRepository extends JpaRepository<FormationLogEntity,Long> {
}
