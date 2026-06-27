package com.utec.builder.patron;

/**
 * DIRECTORA (Director).
 * Define el orden de los pasos para construir recetas predefinidas.
 * Reutiliza el mismo PizzaBuilder para producir distintas pizzas.
 */
public class Pizzeria {

    public Pizza margarita(PizzaBuilder builder) {
        return builder.reset()
                .masa("delgada")
                .salsa("tomate")
                .agregar("mozzarella")
                .agregar("albahaca")
                .construir();
    }

    public Pizza hawaiana(PizzaBuilder builder) {
        return builder.reset()
                .masa("gruesa")
                .salsa("tomate")
                .agregar("jamón")
                .agregar("piña")
                .agregar("queso")
                .construir();
    }

    public Pizza pepperoni(PizzaBuilder builder) {
        return builder.reset()
                .masa("media")
                .salsa("tomate")
                .agregar("queso")
                .agregar("pepperoni")
                .construir();
    }
}
