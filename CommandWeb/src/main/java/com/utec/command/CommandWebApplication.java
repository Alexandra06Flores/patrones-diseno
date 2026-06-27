package com.utec.command;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicación.
 * Al ejecutar main(), Spring Boot levanta un servidor web embebido (Tomcat)
 * en http://localhost:8080
 */
@SpringBootApplication
public class CommandWebApplication {
    public static void main(String[] args) {
        SpringApplication.run(CommandWebApplication.class, args);
        System.out.println("\n==> App lista en: http://localhost:8080\n");
    }
}
