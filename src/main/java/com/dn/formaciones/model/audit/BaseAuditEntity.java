package com.dn.formaciones.model.audit;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
@Accessors(chain = true)
public class BaseAuditEntity {

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    private Boolean active;


    /**
     * Método ejecutado automáticamente antes de persistir la entidad.
     * Establece los campos de auditoría.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.active = true;
    }

    /**
     * Método ejecutado automáticamente antes de actualizar la entidad.
     * Actualiza el campo updatedAt.
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Marca la entidad como eliminada lógicamente.
     * Establece active = false y registra la fecha de eliminación.
     */
    public void softDelete() {
        this.active = false;
        this.deletedAt = LocalDateTime.now();
    }

    /**
     * Restaura una entidad previamente eliminada lógicamente.
     * Establece active = true y limpia la fecha de eliminación.
     */
    public void restore() {
        this.active = true;
        this.deletedAt = null;
    }
}
