package com.restaurante.dto;

/**
 * DTO para información del caché de una orden
 */
public class CacheInfoDTO {
    private String ordenId;
    private String estado;
    private double total;
    private int cantidadItems;
    private long timestampRecepcion;
    private String clienteId;

    public CacheInfoDTO() {
    }

    public CacheInfoDTO(String ordenId, String estado, double total, int cantidadItems, long timestampRecepcion, String clienteId) {
        this.ordenId = ordenId;
        this.estado = estado;
        this.total = total;
        this.cantidadItems = cantidadItems;
        this.timestampRecepcion = timestampRecepcion;
        this.clienteId = clienteId;
    }

    // Getters y Setters
    public String getOrdenId() {
        return ordenId;
    }

    public void setOrdenId(String ordenId) {
        this.ordenId = ordenId;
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

    public int getCantidadItems() {
        return cantidadItems;
    }

    public void setCantidadItems(int cantidadItems) {
        this.cantidadItems = cantidadItems;
    }

    public long getTimestampRecepcion() {
        return timestampRecepcion;
    }

    public void setTimestampRecepcion(long timestampRecepcion) {
        this.timestampRecepcion = timestampRecepcion;
    }

    public String getClienteId() {
        return clienteId;
    }

    public void setClienteId(String clienteId) {
        this.clienteId = clienteId;
    }
}
