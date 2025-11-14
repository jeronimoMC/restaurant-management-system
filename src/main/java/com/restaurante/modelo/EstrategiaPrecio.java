package com.restaurante.modelo;

/**
 * Interfaz para el patrón Strategy
 * Define diferentes estrategias de cálculo de precio
 */
public interface EstrategiaPrecio {
    double calcular(Orden orden);
}

