package com.unamba.backend_tareas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication(scanBasePackages = "com.unamba.backend_tareas")
@EnableJpaAuditing
public class BackendTareasApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendTareasApplication.class, args);
    }
}
