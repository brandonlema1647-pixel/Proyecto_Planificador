package com.utc.planificador.service;

import com.utc.planificador.entity.TareasLaborales;
import com.utc.planificador.repository.TareasLaboralesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareasLaboralesService {

    private final TareasLaboralesRepository repository;

    public TareasLaboralesService(TareasLaboralesRepository repository) {
        this.repository = repository;
    }

    public List<TareasLaborales> obtenerTodasLasTareas() {
        return repository.findAll();
    }

    public List<TareasLaborales> obtenerTareasPendientes() {
        return repository.findByEstado("PENDIENTE");
    }

    public void guardarTarea(TareasLaborales tarea) {
        repository.save(tarea);
    }
 // 1. Método para eliminar una tarea en la base de datos
    public void eliminarPorId(Long id) {
        repository.deleteById(id);
    }

    // 2. Método para buscar una tarea por su ID
    public TareasLaborales obtenerPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
}