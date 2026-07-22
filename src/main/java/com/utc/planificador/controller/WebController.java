package com.utc.planificador.controller;

import com.utc.planificador.service.TareaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    private final TareaService tareaService;

    public WebController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    // Muestra la vista principal con el listado de tareas
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("listaTareas", tareaService.obtenerTodas());
        return "index"; // Busca el archivo index.html en /templates
    }

    // Permite crear una tarea desde un formulario HTML
    @PostMapping("/crear-tarea")
    public String crearTarea(@RequestParam String nombre) {
        tareaService.crearTarea(nombre);
        return "redirect:/"; // Recarga la página principal
    }

    // Botón para forzar la ejecución manual desde la Web
    @PostMapping("/ejecutar-scheduler")
    public String ejecutarManualmente() {
        tareaService.procesarTareasPendientes();
        return "redirect:/";
    }
}