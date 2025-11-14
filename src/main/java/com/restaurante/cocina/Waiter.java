package com.restaurante.cocina;

import com.restaurante.modelo.Orden;

/**
 * Observador que representa a un mesero
 * Patrón Observer
 */
public class Waiter {
    private int id;
    private String nombre;

    public Waiter(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public void update(Orden orden) {
        System.out.println("Mesero " + nombre + " (ID: " + id + ") notificado: Orden #" + 
                          orden.getId() + " está lista para entregar");
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}

