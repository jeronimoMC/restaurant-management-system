package com.restaurante.modelo.estados;

import com.restaurante.modelo.EstadoPedido;
import com.restaurante.modelo.Orden;

/**
 * Estado final cuando la orden ha sido entregada
 * Patrón State
 */
public class EntregadoState implements EstadoPedido {

    @Override
    public void entrarEstado(Orden orden) {
        System.out.println("Orden #" + orden.getId() + " ha sido ENTREGADA");
    }

    @Override
    public void siguienteEstado(Orden orden) {
        // Estado final, no hay siguiente estado
        System.out.println("La orden ya fue entregada, no puede cambiar de estado");
    }

    @Override
    public String getNombreEstado() {
        return "ENTREGADO";
    }
}

