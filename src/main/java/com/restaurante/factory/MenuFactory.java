package com.restaurante.factory;

import com.restaurante.modelo.MenuItem;
import com.restaurante.modelo.PlatoBase;

/**
 * Factory Method para crear diferentes tipos de elementos del menú
 * Patrón Factory Method
 */
public class MenuFactory {
    
    public enum TipoItem {
        PLATO,
        BEBIDA,
        POSTRE
    }

    public static MenuItem createMenuItem(TipoItem tipo, String nombre, String descripcion, double precio) {
        switch (tipo) {
            case PLATO:
                return new PlatoBase(nombre, descripcion, precio);
            case BEBIDA:
                return new PlatoBase(nombre, descripcion, precio);
            case POSTRE:
                return new PlatoBase(nombre, descripcion, precio);
            default:
                return new PlatoBase(nombre, descripcion, precio);
        }
    }

    public static MenuItem createMenuItem(String nombre, String descripcion, double precio) {
        return new PlatoBase(nombre, descripcion, precio);
    }
}

