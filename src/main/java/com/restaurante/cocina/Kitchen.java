package com.restaurante.cocina;

import com.restaurante.modelo.Orden;
import com.restaurante.modelo.estados.EnPreparacionState;
import java.util.ArrayList;
import java.util.List;

/**
 * Cocina real que recibe y procesa órdenes
 * Actúa como Subject en el patrón Observer
 */
public class Kitchen implements KitchenInterface {
    private List<Waiter> observers;
    private static Kitchen instance;

    private Kitchen() {
        this.observers = new ArrayList<>();
    }

    public static synchronized Kitchen getInstance() {
        if (instance == null) {
            instance = new Kitchen();
        }
        return instance;
    }

    @Override
    public void receiveOrder(Orden orden) {
        System.out.println("Cocina recibió orden #" + orden.getId());
        orden.setEstado(new EnPreparacionState());
        
        // Actualizar caché del proxy
        KitchenProxy proxy = KitchenProxy.getInstance();
        proxy.actualizarEstadoEnCache(orden.getId(), orden.getEstado().getNombreEstado());
        
        // NOTA: La orden NO cambia automáticamente a LISTO
        // El chef debe marcarla manualmente como lista desde la interfaz
    }

    // Métodos del patrón Observer
    public void addObserver(Waiter waiter) {
        observers.add(waiter);
    }

    public void removeObserver(Waiter waiter) {
        observers.remove(waiter);
    }

    public void notifyOrderReady(Orden orden) {
        System.out.println("Notificando a " + observers.size() + " mesero(s) que la orden #" + orden.getId() + " está lista");
        
        // Actualizar caché del proxy
        KitchenProxy proxy = KitchenProxy.getInstance();
        proxy.actualizarEstadoEnCache(orden.getId(), orden.getEstado().getNombreEstado());
        
        for (Waiter waiter : observers) {
            waiter.update(orden);
        }
    }

    public List<Waiter> getObservers() {
        return new ArrayList<>(observers);
    }
}

