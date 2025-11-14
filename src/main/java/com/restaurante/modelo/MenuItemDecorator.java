package com.restaurante.modelo;

/**
 * Clase abstracta decoradora
 * Parte del patrón Decorator
 */
public abstract class MenuItemDecorator extends MenuItem {
    protected MenuItem menuItem;

    public MenuItemDecorator(MenuItem menuItem) {
        super(menuItem.getNombre(), menuItem.getDescripcion(), menuItem.getPrecioBase());
        this.menuItem = menuItem;
    }

    @Override
    public abstract double getPrecio();

    @Override
    public abstract String getDescripcion();
}

