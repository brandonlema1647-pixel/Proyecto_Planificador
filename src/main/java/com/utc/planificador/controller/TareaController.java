package com.utc.planificador.controller;

import com.utc.planificador.entity.TareaEntity;
import com.utc.planificador.service.TareaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping
    public List<TareaEntity> listar() {
        return tareaService.obtenerTodas();
    }

    @PostMapping
    public TareaEntity crear(@RequestParam String nombre) {
        return tareaService.crearTarea(nombre);
    }

    // Endpoint opcional para forzar la ejecución manual sin esperar al Scheduler
    @PostMapping("/ejecutar-ahora")
    public String ejecutarManualmente() {
        tareaService.procesarTareasPendientes();
        return "Procesamiento manual activado con éxito.";
    }
}