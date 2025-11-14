package com.restaurante.cocina;

import com.restaurante.modelo.Orden;

/**
 * Comando concreto para enviar una orden a la cocina
 * Patrón Command
 */
public class PlaceOrderCommand implements OrderCommand {
    private Orden orden;
    private KitchenInterface receiver;

    public PlaceOrderCommand(Orden orden, KitchenInterface receiver) {
        this.orden = orden;
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        receiver.receiveOrder(orden);
    }

    @Override
    public void undo() {
        // Implementación para cancelar orden si es necesario
        System.out.println("Orden #" + orden.getId() + " cancelada");
    }
}

