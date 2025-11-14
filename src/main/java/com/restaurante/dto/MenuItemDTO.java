package com.restaurante.dto;

/**
 * DTO para representar un item del menú
 */
public class MenuItemDTO {
    private String id;
    private String nombre;
    private String descripcion;
    private double precio;
    private String tipo; // PLATO, BEBIDA, POSTRE

    public MenuItemDTO() {
    }

    public MenuItemDTO(String id, String nombre, String descripcion, double precio, String tipo) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.tipo = tipo;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
