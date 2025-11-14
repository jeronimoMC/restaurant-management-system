package com.restaurante.modelo;

/**
 * Clase abstracta base que representa un elemento del menú del restaurante.
 * 
 * <p>Esta clase forma parte del patrón Decorator, permitiendo que los elementos
 * del menú puedan ser decorados con ingredientes adicionales sin modificar
 * su estructura original.
 * 
 * <p>Implementa el principio de Abierto/Cerrado: abierto para extensión
 * (mediante decoradores) pero cerrado para modificación.
 * 
 * @author Sistema Restaurante
 * @version 1.0
 * @see MenuItemDecorator
 * @see PlatoBase
 */
public abstract class MenuItem {
    
    /** Nombre del elemento del menú (ej: "Hamburguesa Clásica") */
    protected String nombre;
    
    /** Descripción detallada del elemento */
    protected String descripcion;
    
    /** Precio base del elemento sin decoraciones */
    protected double precioBase;

    /**
     * Constructor para crear un elemento del menú.
     * 
     * @param nombre Nombre del elemento (no puede ser null o vacío)
     * @param descripcion Descripción del elemento
     * @param precioBase Precio base del elemento (debe ser >= 0)
     * @throws IllegalArgumentException si el nombre es null o vacío, o si el precio es negativo
     */
    public MenuItem(String nombre, String descripcion, double precioBase) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del item no puede ser nulo o vacío");
        }
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio base no puede ser negativo");
        }
        
        this.nombre = nombre;
        this.descripcion = descripcion != null ? descripcion : "";
        this.precioBase = precioBase;
    }

    /**
     * Calcula el precio total del elemento, incluyendo decoraciones si las hay.
     * 
     * @return Precio total del elemento (siempre >= 0)
     */
    public abstract double getPrecio();
    
    /**
     * Obtiene la descripción completa del elemento, incluyendo decoraciones.
     * 
     * @return Descripción completa del elemento
     */
    public abstract String getDescripcion();

    /**
     * Obtiene el nombre del elemento del menú.
     * 
     * @return Nombre del elemento (nunca null)
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el precio base del elemento sin decoraciones.
     * 
     * @return Precio base (siempre >= 0)
     */
    public double getPrecioBase() {
        return precioBase;
    }
}

