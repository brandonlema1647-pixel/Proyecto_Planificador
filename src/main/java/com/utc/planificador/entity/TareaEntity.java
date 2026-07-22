package com.utc.planificador.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tareas")
public class TareaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String estado; // ej: "PENDIENTE", "EN_PROCESO", "COMPLETADO"
    private LocalDateTime fechaEjecucion;

    // Constructores, Getters y Setters
    public TareaEntity() {}

    public TareaEntity(String nombre, String estado, LocalDateTime fechaEjecucion) {
        this.nombre = nombre;
        this.estado = estado;
        this.fechaEjecucion = fechaEjecucion;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public LocalDateTime getFechaEjecucion() { return fechaEjecucion; }
    public void setFechaEjecucion(LocalDateTime fechaEjecucion) { this.fechaEjecucion = fechaEjecucion; }
}