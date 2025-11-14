package com.restaurante.modelo;

/**
 * Decorador concreto para agregar ingredientes extra
 * Ejemplo: queso, tocino, etc.
 */
public class ExtraIngrediente extends MenuItemDecorator {
    private String ingredienteExtra;
    private double precioExtra;

    public ExtraIngrediente(MenuItem menuItem, String ingredienteExtra, double precioExtra) {
        super(menuItem);
        this.ingredienteExtra = ingredienteExtra;
        this.precioExtra = precioExtra;
    }

    @Override
    public double getPrecio() {
        return menuItem.getPrecio() + precioExtra;
    }

    @Override
    public String getDescripcion() {
        return menuItem.getDescripcion() + ", extra: " + ingredienteExtra;
    }

    public String getIngredienteExtra() {
        return ingredienteExtra;
    }
}

