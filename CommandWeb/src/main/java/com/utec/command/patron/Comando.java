package com.utec.command.patron;

/**
 * COMMAND (interfaz).
 * Declara los métodos comunes a todos los comandos concretos.
 * execute() ejecuta la acción; undo() la revierte.
 */
public interface Comando {
    void execute();
    void undo();
    String descripcion();
}
