package com.dn.formaciones.repository;

import com.dn.formaciones.model.MyTeamEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface IMyTeamRepository extends JpaRepository<MyTeamEntity, Long> {

    Optional<MyTeamEntity> findByEmail(String code);

    @Query("""
            SELECT m.email FROM MyTeamEntity m WHERE m.flagIsWorker = true
            """)
    List<String> findAllEmails();

    Page<MyTeamEntity> findAll(Pageable pageable);

}
