package com.utc.planificador.service;

import com.utc.planificador.entity.TareasLaborales;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanificadorService {

    private final TareasLaboralesService tareasService;
    private boolean simulacionActiva = false; 

    public PlanificadorService(TareasLaboralesService tareasService) {
        this.tareasService = tareasService;
    }

    public void iniciarSimulacion() {
        this.simulacionActiva = true;
    }

    public void detenerSimulacion() {
        this.simulacionActiva = false;
    }

    // Usamos fixedDelay de 1 segundo para que trabaje de forma fluida
    @Scheduled(fixedDelay = 1000) 
    public void procesarTareasVoraz() {
        if (!simulacionActiva) {
            return; 
        }

        List<TareasLaborales> tareasPendientes = tareasService.obtenerTareasPendientes();

        if (tareasPendientes.isEmpty()) {
            this.simulacionActiva = false; // Se apaga solo si no hay tareas
            return; 
        }

        // ALGORITMO VORAZ (Greedy)
        tareasPendientes.sort((t1, t2) -> {
            double ratio1 = (double) t1.getPrioridad() / t1.getDuracion();
            double ratio2 = (double) t2.getPrioridad() / t2.getDuracion();
            return Double.compare(ratio2, ratio1);
        });

        TareasLaborales tareaOptima = tareasPendientes.get(0);

        try {
            Thread.sleep(tareaOptima.getDuracion() * 1000L); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        tareaOptima.setEstado("COMPLETADA");
        tareasService.guardarTarea(tareaOptima);
    }
}