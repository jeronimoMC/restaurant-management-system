package com.restaurante.dto;

import java.util.List;

/**
 * DTO para representar una orden
 */
public class OrdenDTO {
    private String id;
    private String clienteId;
    private List<MenuItemDTO> items;
    private String estado;
    private double total;
    private long timestampCreacion;
    private String observaciones;

    public OrdenDTO() {
    }

    public OrdenDTO(String id, String clienteId, List<MenuItemDTO> items, String estado, double total, long timestampCreacion) {
        this.id = id;
        this.clienteId = clienteId;
        this.items = items;
        this.estado = estado;
        this.total = total;
        this.timestampCreacion = timestampCreacion;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getClienteId() {
        return clienteId;
    }

    public void setClienteId(String clienteId) {
        this.clienteId = clienteId;
    }

    public List<MenuItemDTO> getItems() {
        return items;
    }

    public void setItems(List<MenuItemDTO> items) {
        this.items = items;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public long getTimestampCreacion() {
        return timestampCreacion;
    }

    public void setTimestampCreacion(long timestampCreacion) {
        this.timestampCreacion = timestampCreacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
