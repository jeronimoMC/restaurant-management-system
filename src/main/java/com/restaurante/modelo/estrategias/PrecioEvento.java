package com.restaurante.modelo.estrategias;

import com.restaurante.modelo.EstrategiaPrecio;
import com.restaurante.modelo.MenuItem;
import com.restaurante.modelo.Orden;

/**
 * Estrategia de precio para eventos especiales
 * Aplica un descuento o recargo según el evento
 * Patrón Strategy
 */
public class PrecioEvento implements EstrategiaPrecio {
    private double factorDescuento; // Ej: 0.9 para 10% de descuento

    public PrecioEvento(double factorDescuento) {
        this.factorDescuento = factorDescuento;
    }

    @Override
    public double calcular(Orden orden) {
        double total = 0.0;
        for (MenuItem item : orden.getItems()) {
            total += item.getPrecio();
        }
        return total * factorDescuento;
    }
}

