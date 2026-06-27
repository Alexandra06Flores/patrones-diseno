package com.utec.command.controller;

import com.utec.command.patron.*;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * CLIENTE (en términos del patrón) + capa web.
 * Crea los receptores (luces), el invoker (control remoto) y los comandos.
 * Cada endpoint HTTP que llama la página web dispara un comando.
 */
@RestController
@RequestMapping("/api")
public class ControlController {

    // Receptores
    private final Luz luzSala    = new Luz("Sala");
    private final Luz luzCocina  = new Luz("Cocina");
    private final Luz luzCuarto  = new Luz("Cuarto");

    // Invoker
    private final ControlRemoto control = new ControlRemoto();

    private Luz porNombre(String nombre) {
        return switch (nombre) {
            case "Sala"   -> luzSala;
            case "Cocina" -> luzCocina;
            case "Cuarto" -> luzCuarto;
            default       -> throw new IllegalArgumentException("Luz desconocida: " + nombre);
        };
    }

    /** Enciende una luz creando y ejecutando un comando EncenderLuz. */
    @PostMapping("/encender/{luz}")
    public Map<String, Object> encender(@PathVariable String luz) {
        Comando cmd = new EncenderLuz(porNombre(luz));
        control.presionarBoton(cmd);
        return estado("Ejecutado: " + cmd.descripcion());
    }

    /** Apaga una luz creando y ejecutando un comando ApagarLuz. */
    @PostMapping("/apagar/{luz}")
    public Map<String, Object> apagar(@PathVariable String luz) {
        Comando cmd = new ApagarLuz(porNombre(luz));
        control.presionarBoton(cmd);
        return estado("Ejecutado: " + cmd.descripcion());
    }

    /** Deshace la última acción usando el historial del invoker. */
    @PostMapping("/undo")
    public Map<String, Object> undo() {
        String msg = control.presionarUndo();
        return estado(msg);
    }

    /** Devuelve el estado actual de las luces (para refrescar la web). */
    @GetMapping("/estado")
    public Map<String, Object> estadoActual() {
        return estado("Estado actual");
    }

    private Map<String, Object> estado(String mensaje) {
        Map<String, Object> resp = new LinkedHashMap<>();
        Map<String, Boolean> luces = new LinkedHashMap<>();
        luces.put("Sala",   luzSala.estaEncendida());
        luces.put("Cocina", luzCocina.estaEncendida());
        luces.put("Cuarto", luzCuarto.estaEncendida());
        resp.put("luces", luces);
        resp.put("mensaje", mensaje);
        resp.put("hayHistorial", control.hayHistorial());
        return resp;
    }
}
