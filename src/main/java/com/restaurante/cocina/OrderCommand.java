package com.restaurante.cocina;

/**
 * Interfaz para el patrón Command
 */
public interface OrderCommand {
    void execute();
    void undo();
}

