package com.restaurante.modelo;

/**
 * Interfaz para el patrón State
 * Define los estados posibles de una orden
 */
public interface EstadoPedido {
    void entrarEstado(Orden orden);
    void siguienteEstado(Orden orden);
    String getNombreEstado();
}

