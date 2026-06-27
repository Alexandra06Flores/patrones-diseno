package com.utec.command.patron;

/**
 * RECEPTOR (Receiver).
 * Contiene la lógica de negocio real. Sabe encender y apagar la luz.
 * Los comandos delegan el trabajo a esta clase.
 */
public class Luz {

    private final String ubicacion;
    private boolean encendida = false;

    public Luz(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void encender() {
        encendida = true;
    }

    public void apagar() {
        encendida = false;
    }

    public boolean estaEncendida() {
        return encendida;
    }

    public String getUbicacion() {
        return ubicacion;
    }
}
