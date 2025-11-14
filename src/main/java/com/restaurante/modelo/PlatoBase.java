package com.restaurante.modelo;

/**
 * Implementación concreta de MenuItem
 * Representa un plato base sin decoraciones
 */
public class PlatoBase extends MenuItem {

    public PlatoBase(String nombre, String descripcion, double precioBase) {
        super(nombre, descripcion, precioBase);
    }

    @Override
    public double getPrecio() {
        return precioBase;
    }

    @Override
    public String getDescripcion() {
        return descripcion;
    }
}

