package com.restaurante.cocina;

import com.restaurante.modelo.Orden;

/**
 * Comando concreto para cancelar una orden
 * Patrón Command
 */
public class CancelOrderCommand implements OrderCommand {
    private Orden orden;
    private KitchenInterface receiver;

    public CancelOrderCommand(Orden orden, KitchenInterface receiver) {
        this.orden = orden;
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        // Lógica para cancelar orden
        System.out.println("Cancelando orden #" + orden.getId());
    }

    @Override
    public void undo() {
        // Re-enviar orden
        receiver.receiveOrder(orden);
    }
}

