package com.utec.builder.patron;

/**
 * BUILDER (Constructor Concreto).
 * Construye la pizza paso a paso. Cada método devuelve "this" para
 * permitir encadenar llamadas (interfaz fluida).
 */
public class PizzaBuilder {

    private Pizza pizza = new Pizza();

    /** Reinicia el constructor para empezar una pizza nueva. */
    public PizzaBuilder reset() {
        this.pizza = new Pizza();
        return this;
    }

    public PizzaBuilder masa(String tipo) {
        pizza.setMasa(tipo);
        return this;
    }

    public PizzaBuilder salsa(String tipo) {
        pizza.setSalsa(tipo);
        return this;
    }

    public PizzaBuilder agregar(String ingrediente) {
        pizza.agregarIngrediente(ingrediente);
        return this;
    }

    /** Extrae el producto terminado. */
    public Pizza construir() {
        return pizza;
    }
}
