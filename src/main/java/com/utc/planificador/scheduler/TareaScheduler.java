package com.utc.planificador.scheduler;

import com.utc.planificador.service.TareaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TareaScheduler {

    private final TareaService tareaService;

    public TareaScheduler(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    // Se ejecuta automáticamente cada 10 segundos
    @Scheduled(fixedRate = 10000)
    public void ejecutarJobAutomatico() {
        System.out.println(" Cron Job: Buscando y procesando tareas pendientes...");
        tareaService.procesarTareasPendientes();
    }
}