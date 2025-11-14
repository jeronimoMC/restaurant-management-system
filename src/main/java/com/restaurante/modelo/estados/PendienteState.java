package com.restaurante.modelo.estados;

import com.restaurante.modelo.EstadoPedido;
import com.restaurante.modelo.Orden;

/**
 * Estado inicial de una orden
 * Patrón State
 */
public class PendienteState implements EstadoPedido {

    @Override
    public void entrarEstado(Orden orden) {
        System.out.println("Orden #" + orden.getId() + " está PENDIENTE");
    }

    @Override
    public void siguienteEstado(Orden orden) {
        orden.setEstado(new EnPreparacionState());
    }

    @Override
    public String getNombreEstado() {
        return "PENDIENTE";
    }
}

