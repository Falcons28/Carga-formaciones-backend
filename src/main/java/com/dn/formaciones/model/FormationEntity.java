package com.dn.formaciones.model;

import com.dn.formaciones.model.audit.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Entity
@Table(name = "formation")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
@Accessors(chain = true)
public class FormationEntity extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(name = "title_file", length = 255)
    private String titleFile;

    private String coach;

    @Column(name = "date_init", nullable = false)
    private LocalDateTime dateInit;

    @Column(name = "date_end", nullable = false)
    private LocalDateTime dateEnd;

    @Column(name = "duration_min", nullable = false)
    private Integer durationMin;

    @Column(name = "id_user")
    private Integer idUser;

    // Campos nuevos

    @Column(length = 255)
    private String provider;

    @Column(length = 255)
    private String province;

    @Column(name = "formation_type", length = 100)
    private String formationType;

    @Column(length = 100)
    private String modality;

    @Column(columnDefinition = "TEXT")
    private String description;  // main contents

    @Column(columnDefinition = "TEXT")
    private String objective;

    private Integer duration;

    @Column(name = "trainer_email", length = 255)
    private String trainerEmail;

    @Column(name = "trainer_first_name", length = 255)
    private String trainerFirstName;

    @Column(name = "trainer_last_name", length = 255)
    private String trainerLastName;
}
