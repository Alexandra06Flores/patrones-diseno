package com.utec.command.patron;

/**
 * COMANDO CONCRETO.
 * Implementa la acción de apagar. undo() vuelve a encender.
 */
public class ApagarLuz implements Comando {

    private final Luz luz;

    public ApagarLuz(Luz luz) {
        this.luz = luz;
    }

    @Override
    public void execute() {
        luz.apagar();
    }

    @Override
    public void undo() {
        luz.encender();
    }

    @Override
    public String descripcion() {
        return "Apagar " + luz.getUbicacion();
    }
}
