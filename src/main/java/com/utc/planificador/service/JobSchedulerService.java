package com.utc.planificador.service;

import com.utc.planificador.entity.Tarea;
import com.utc.planificador.repository.TareaRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobSchedulerService {

    private final TareaRepository tareaRepository;

    public JobSchedulerService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    /**
     * ALGORITMO VORAZ (GREEDY SELECTION)
     * Selecciona y ordena por el ratio Beneficio / Duración.
     */
    public List<Tarea> seleccionarTareasOptimas(int tiempoMaximoServidor) {
        List<Tarea> pendientes = tareaRepository.findByEjecutadaFalse();

        // Elección Voraz: Ordenar de mayor a menor beneficio relativo
        pendientes.sort((t1, t2) -> Double.compare(
            (double) t2.getBeneficio() / t2.getDuracion(),
            (double) t1.getBeneficio() / t1.getDuracion()
        ));

        List<Tarea> seleccionadas = new ArrayList<>();
        int tiempoAcumulado = 0;

        for (Tarea tarea : pendientes) {
            if (tiempoAcumulado + tarea.getDuracion() <= tiempoMaximoServidor) {
                seleccionadas.add(tarea);
                tiempoAcumulado += tarea.getDuracion();
            }
        }
        return seleccionadas;
    }

    /**
     * Proceso en segundo plano (@Scheduled)
     * SOLO MONITOREA EN CONSOLA. Ya NO guarda 'ejecutada = true' en PostgreSQL.
     */
    @Scheduled(fixedRate = 10000)
    public void monitorearScheduler() {
        List<Tarea> seleccionadas = seleccionarTareasOptimas(60);
        if (!seleccionadas.isEmpty()) {
            System.out.println("--- [EVALUACIÓN VORAZ EN SEGUNDO PLANO] ---");
            for (Tarea t : seleccionadas) {
                System.out.println("Tarea en Cola: " + t.getNombre() + 
                                   " | Ratio B/D: " + ((double) t.getBeneficio() / t.getDuracion()));
            }
        }
    }
}