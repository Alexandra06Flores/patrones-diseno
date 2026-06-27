package com.utec.builder.controller;

import com.utec.builder.patron.*;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * CLIENTE (en términos del patrón) + capa web.
 * Recibe peticiones de la página y usa el PizzaBuilder (paso a paso)
 * o la Pizzeria (Director, recetas) para construir la pizza.
 */
@RestController
@RequestMapping("/api")
public class PizzaController {

    private final Pizzeria pizzeria = new Pizzeria();

    /** Petición que llega desde la web con la config personalizada. */
    public record PizzaRequest(String masa, String salsa, List<String> ingredientes) {}

    /** Construcción PERSONALIZADA paso a paso (Builder directo). */
    @PostMapping("/personalizada")
    public Map<String, Object> personalizada(@RequestBody PizzaRequest req) {
        PizzaBuilder builder = new PizzaBuilder();
        builder.masa(req.masa()).salsa(req.salsa());
        if (req.ingredientes() != null) {
            for (String ing : req.ingredientes()) {
                builder.agregar(ing);
            }
        }
        Pizza pizza = builder.construir();
        return respuesta(pizza, "Construida paso a paso con el Builder");
    }

    /** Construcción con receta predefinida (usa el Director). */
    @PostMapping("/receta/{nombre}")
    public Map<String, Object> receta(@PathVariable String nombre) {
        PizzaBuilder builder = new PizzaBuilder();
        Pizza pizza = switch (nombre) {
            case "margarita" -> pizzeria.margarita(builder);
            case "hawaiana"  -> pizzeria.hawaiana(builder);
            case "pepperoni" -> pizzeria.pepperoni(builder);
            default -> throw new IllegalArgumentException("Receta desconocida: " + nombre);
        };
        return respuesta(pizza, "Receta '" + nombre + "' construida por el Director");
    }

    private Map<String, Object> respuesta(Pizza pizza, String mensaje) {
        Map<String, Object> resp = new LinkedHashMap<>();
        resp.put("masa", pizza.getMasa());
        resp.put("salsa", pizza.getSalsa());
        resp.put("ingredientes", pizza.getIngredientes());
        resp.put("resumen", pizza.resumen());
        resp.put("mensaje", mensaje);
        return resp;
    }
}
