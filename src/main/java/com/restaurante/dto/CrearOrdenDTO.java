package com.restaurante.dto;

import java.util.List;

/**
 * DTO para crear una nueva orden
 */
public class CrearOrdenDTO {
    private String clienteId;
    private List<String> itemIds; // IDs de los items del menú
    private List<String> extras; // Extras opcionales
    private String observaciones; // Observaciones del cliente (alergias, restricciones, etc.)

    public CrearOrdenDTO() {
    }

    public CrearOrdenDTO(String clienteId, List<String> itemIds, List<String> extras) {
        this.clienteId = clienteId;
        this.itemIds = itemIds;
        this.extras = extras;
    }

    // Getters y Setters
    public String getClienteId() {
        return clienteId;
    }

    public void setClienteId(String clienteId) {
        this.clienteId = clienteId;
    }

    public List<String> getItemIds() {
        return itemIds;
    }

    public void setItemIds(List<String> itemIds) {
        this.itemIds = itemIds;
    }

    public List<String> getExtras() {
        return extras;
    }

    public void setExtras(List<String> extras) {
        this.extras = extras;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
