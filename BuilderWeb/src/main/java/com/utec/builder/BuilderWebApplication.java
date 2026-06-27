package com.utec.builder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada. Levanta el servidor web en http://localhost:8080
 */
@SpringBootApplication
public class BuilderWebApplication {
    public static void main(String[] args) {
        SpringApplication.run(BuilderWebApplication.class, args);
        System.out.println("\n==> App lista en: http://localhost:8080\n");
    }
}
