package com.utec.builder.patron;

import java.util.ArrayList;
import java.util.List;

/**
 * PRODUCTO (Product).
 * El objeto complejo que se construye paso a paso.
 */
public class Pizza {

    private String masa = "—";
    private String salsa = "—";
    private final List<String> ingredientes = new ArrayList<>();

    void setMasa(String masa)         { this.masa = masa; }
    void setSalsa(String salsa)       { this.salsa = salsa; }
    void agregarIngrediente(String i) { ingredientes.add(i); }

    public String getMasa()                 { return masa; }
    public String getSalsa()                { return salsa; }
    public List<String> getIngredientes()   { return ingredientes; }

    public String resumen() {
        return "Pizza de masa " + masa + ", salsa " + salsa +
               ", con: " + (ingredientes.isEmpty() ? "(sin ingredientes)" : String.join(", ", ingredientes));
    }
}
