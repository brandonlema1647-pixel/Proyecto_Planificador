package com.utc.planificador.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tareas")
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int duracion;   
    private int beneficio;  
    private boolean ejecutada;

    public Tarea() {}

    public Tarea(String nombre, int duracion, int beneficio) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.beneficio = beneficio;
        this.ejecutada = false;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }
    public int getBeneficio() { return beneficio; }
    public void setBeneficio(int beneficio) { this.beneficio = beneficio; }
    public boolean isEjecutada() { return ejecutada; }
    public void setEjecutada(boolean ejecutada) { this.ejecutada = ejecutada; }
}