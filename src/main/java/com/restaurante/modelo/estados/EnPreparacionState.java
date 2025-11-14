package com.restaurante.modelo.estados;

import com.restaurante.modelo.EstadoPedido;
import com.restaurante.modelo.Orden;

/**
 * Estado cuando la orden está siendo preparada en cocina
 * Patrón State
 */
public class EnPreparacionState implements EstadoPedido {

    @Override
    public void entrarEstado(Orden orden) {
        System.out.println("Orden #" + orden.getId() + " está EN PREPARACIÓN");
    }

    @Override
    public void siguienteEstado(Orden orden) {
        orden.setEstado(new ListoState());
    }

    @Override
    public String getNombreEstado() {
        return "EN_PREPARACION";
    }
}

