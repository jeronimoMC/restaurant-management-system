package com.restaurante.modelo.estados;

import com.restaurante.modelo.EstadoPedido;
import com.restaurante.modelo.Orden;

/**
 * Estado cuando la orden está lista para ser entregada
 * Patrón State - Notifica a los meseros
 */
public class ListoState implements EstadoPedido {

    @Override
    public void entrarEstado(Orden orden) {
        System.out.println("Orden #" + orden.getId() + " está LISTA");
        // La notificación a meseros se maneja en la cocina mediante Observer
    }

    @Override
    public void siguienteEstado(Orden orden) {
        orden.setEstado(new EntregadoState());
    }

    @Override
    public String getNombreEstado() {
        return "LISTO";
    }
}

