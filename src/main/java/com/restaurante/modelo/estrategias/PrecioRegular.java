package com.restaurante.modelo.estrategias;

import com.restaurante.modelo.EstrategiaPrecio;
import com.restaurante.modelo.MenuItem;
import com.restaurante.modelo.Orden;

/**
 * Estrategia de precio regular
 * Patrón Strategy
 */
public class PrecioRegular implements EstrategiaPrecio {

    @Override
    public double calcular(Orden orden) {
        double total = 0.0;
        for (MenuItem item : orden.getItems()) {
            total += item.getPrecio();
        }
        return total;
    }
}

