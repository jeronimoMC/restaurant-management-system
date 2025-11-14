package com.restaurante.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Memento para guardar el estado de una orden
 * Patrón Memento
 */
public class OrdenMemento {
    private String id;
    private List<MenuItem> items;
    private String clienteId;
    private long timestampCreacion;
    private String estadoNombre;
    private double total;
    private String observaciones;

    public OrdenMemento(Orden orden) {
        this.id = orden.getId();
        this.items = new ArrayList<>(orden.getItems());
        this.clienteId = orden.getClienteId();
        this.timestampCreacion = orden.getTimestampCreacion();
        this.estadoNombre = orden.getEstado().getNombreEstado();
        this.total = orden.getTotal();
        this.observaciones = orden.getObservaciones();
    }

    // Getters
    public String getId() {
        return id;
    }

    public List<MenuItem> getItems() {
        return new ArrayList<>(items);
    }

    public String getClienteId() {
        return clienteId;
    }

    public long getTimestampCreacion() {
        return timestampCreacion;
    }

    public String getEstadoNombre() {
        return estadoNombre;
    }

    public double getTotal() {
        return total;
    }

    public String getObservaciones() {
        return observaciones;
    }
}

