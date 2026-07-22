package com.utc.planificador.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tareas_laborales")
public class TareasLaborales {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int prioridad; // Ejemplo: 1 a 10 (10 es la más alta)
    private int duracion;  // Tiempo estimado en segundos
    private String estado; // "PENDIENTE" o "COMPLETADA"

    // Constructores
    public TareasLaborales() {}

    public TareasLaborales(String nombre, int prioridad, int duracion, String estado) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.duracion = duracion;
        this.estado = estado;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getPrioridad() { return prioridad; }
    public void setPrioridad(int prioridad) { this.prioridad = prioridad; }
    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}