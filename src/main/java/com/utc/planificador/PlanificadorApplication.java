package com.utc.planificador;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // <-- ¡Clave para habilitar los schedulers!
public class PlanificadorApplication {

    public static void main(String[] args) {
        SpringApplication.run(PlanificadorApplication.class, args);
    }
}
