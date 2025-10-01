package com.dn.formaciones.model;

import com.dn.formaciones.model.audit.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.Accessors;


@Entity
@Table(name = "formation_detail")
@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Accessors(chain = true)
public class FormationDetailEntity  extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_formation", nullable = false)
    private FormationEntity formation;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "email", referencedColumnName = "email")
    private MyTeamEntity team;

    @Column(name = "duration_min_participation")
    private Integer durationMinParticipation;

    @Column(name = "id_user")
    private Integer idUser;
}