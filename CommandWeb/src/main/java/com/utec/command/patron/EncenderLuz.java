package com.utec.command.patron;

/**
 * COMANDO CONCRETO.
 * Implementa la acción de encender. Guarda una referencia al receptor (Luz)
 * y delega en él. undo() hace la operación inversa.
 */
public class EncenderLuz implements Comando {

    private final Luz luz;

    public EncenderLuz(Luz luz) {
        this.luz = luz;
    }

    @Override
    public void execute() {
        luz.encender();
    }

    @Override
    public void undo() {
        luz.apagar();
    }

    @Override
    public String descripcion() {
        return "Encender " + luz.getUbicacion();
    }
}
