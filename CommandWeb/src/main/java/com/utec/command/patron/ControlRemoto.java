package com.utec.command.patron;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * EMISOR (Invoker).
 * Dispara comandos sin conocer sus detalles y guarda un historial
 * (pila LIFO) para poder deshacer la última acción.
 */
public class ControlRemoto {

    private final Deque<Comando> historial = new ArrayDeque<>();

    /** Ejecuta un comando y lo apila en el historial. */
    public void presionarBoton(Comando comando) {
        comando.execute();
        historial.push(comando);
    }

    /** Deshace el último comando ejecutado, si existe. */
    public String presionarUndo() {
        if (historial.isEmpty()) {
            return "No hay acciones que deshacer";
        }
        Comando ultimo = historial.pop();
        ultimo.undo();
        return "Deshecho: " + ultimo.descripcion();
    }

    public boolean hayHistorial() {
        return !historial.isEmpty();
    }
}
