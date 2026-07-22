package com.utc.planificador.service;

import com.utc.planificador.entity.TareaEntity;
import com.utc.planificador.repository.TareaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    // Método que usará el Scheduler en segundo plano
    public void procesarTareasPendientes() {
        List<TareaEntity> pendientes = tareaRepository.findByEstado("PENDIENTE");
        
        for (TareaEntity tarea : pendientes) {
            System.out.println("Procesando tarea: " + tarea.getNombre());
            tarea.setEstado("COMPLETADO");
            tarea.setFechaEjecucion(LocalDateTime.now());
            tareaRepository.save(tarea);
        }
    }

    // Métodos para el Controller
    public List<TareaEntity> obtenerTodas() {
        return tareaRepository.findAll();
    }

    public TareaEntity crearTarea(String nombre) {
        TareaEntity nueva = new TareaEntity(nombre, "PENDIENTE", LocalDateTime.now());
        return tareaRepository.save(nueva);
    }
}