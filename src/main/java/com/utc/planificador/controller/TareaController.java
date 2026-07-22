package com.utc.planificador.controller;

import com.utc.planificador.entity.Tarea;
import com.utc.planificador.repository.TareaRepository;
import com.utc.planificador.service.JobSchedulerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tareas")
public class TareaController {

    private final TareaRepository tareaRepository;
    private final JobSchedulerService schedulerService;

    public TareaController(TareaRepository tareaRepository, JobSchedulerService schedulerService) {
        this.tareaRepository = tareaRepository;
        this.schedulerService = schedulerService;
    }
    

    @GetMapping
    public String listarTareas(Model model) {
        model.addAttribute("todasLasTareas", tareaRepository.findAll());
        model.addAttribute("tareasSeleccionadas", schedulerService.seleccionarTareasOptimas(60));
        return "index";
    }

    @PostMapping("/guardar")
    public String guardarTarea(@RequestParam String nombre, @RequestParam int duracion, @RequestParam int beneficio) {
        Tarea nuevaTarea = new Tarea(nombre, duracion, beneficio);
        tareaRepository.save(nuevaTarea);
        return "redirect:/tareas";
    }
    
    @PostMapping("/completar/{id}")
    public String completarTarea(@PathVariable Long id) {
        tareaRepository.findById(id).ifPresent(tarea -> {
            tarea.setEjecutada(true);
            tareaRepository.save(tarea);
        });
        return "redirect:/tareas";
    }
}
