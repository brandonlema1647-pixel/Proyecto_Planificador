package com.utc.planificador.controller;

import com.utc.planificador.entity.TareasLaborales;
import com.utc.planificador.service.PlanificadorService;
import com.utc.planificador.service.TareasLaboralesService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class TareasLaboralesController {

    private final TareasLaboralesService tareasService;
    private final PlanificadorService planificadorService;

    public TareasLaboralesController(TareasLaboralesService tareasService, PlanificadorService planificadorService) {
        this.tareasService = tareasService;
        this.planificadorService = planificadorService;
    }

    @GetMapping("/")
    public String verDashboard(Model model) {
        model.addAttribute("tareas", tareasService.obtenerTodasLasTareas());
        return "dashboard"; 
    }

    @PostMapping("/guardarTarea")
    public String guardarTarea(@RequestParam String nombre, 
                               @RequestParam int prioridad, 
                               @RequestParam int duracion) {
        
        if (prioridad > 10) prioridad = 10;
        if (prioridad < 1) prioridad = 1;

        TareasLaborales nuevaTarea = new TareasLaborales(nombre, prioridad, duracion, "PENDIENTE");
        tareasService.guardarTarea(nuevaTarea);
        return "redirect:/";
    }

    @GetMapping("/api/tareas")
    @ResponseBody
    public List<TareasLaborales> obtenerDatosSilenciosamente() {
        return tareasService.obtenerTodasLasTareas();
    }

    @PostMapping("/iniciarSimulacion")
    @ResponseBody
    public String arrancarAlgoritmo() {
        planificadorService.iniciarSimulacion();
        return "OK";
    }

    @PostMapping("/detenerSimulacion")
    @ResponseBody
    public String detenerAlgoritmo() {
        planificadorService.detenerSimulacion();
        return "OK";
    }

    @GetMapping("/api/plan")
    @ResponseBody
    public List<Map<String, Object>> obtenerPlanVoraz() {
        List<TareasLaborales> pendientes = tareasService.obtenerTareasPendientes();
        
        pendientes.sort((t1, t2) -> {
            double ratio1 = (double) t1.getPrioridad() / t1.getDuracion();
            double ratio2 = (double) t2.getPrioridad() / t2.getDuracion();
            return Double.compare(ratio2, ratio1);
        });

        List<Map<String, Object>> plan = new ArrayList<>();
        for (int i = 0; i < pendientes.size(); i++) {
            TareasLaborales t = pendientes.get(i);
            Map<String, Object> info = new HashMap<>();
            info.put("id", t.getId());
            info.put("orden", i + 1);
            info.put("nombre", t.getNombre());
            info.put("formula", t.getPrioridad() + " / " + t.getDuracion());
            info.put("rentabilidad", String.format("%.2f", ((double)t.getPrioridad() / t.getDuracion())));
            plan.add(info);
        }
        return plan;
    }
 // 1. Endpoint para Eliminar Tarea
    @GetMapping("/eliminar/{id}")
    public String eliminarTarea(@PathVariable("id") Long id) {
        tareasService.eliminarPorId(id);
        return "redirect:/";
    }

    // 2. Endpoint para cargar la pantalla de Edición
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, Model model) {
        TareasLaborales tarea = tareasService.obtenerPorId(id);
        model.addAttribute("tarea", tarea);
        return "editar";
    }

    // 3. Endpoint para procesar la actualización
    @PostMapping("/actualizarTarea")
    public String actualizarTarea(@ModelAttribute TareasLaborales tarea) {
        if (tarea.getPrioridad() > 10) tarea.setPrioridad(10);
        if (tarea.getPrioridad() < 1) tarea.setPrioridad(1);
        
        tareasService.guardarTarea(tarea);
        return "redirect:/";
    }
}