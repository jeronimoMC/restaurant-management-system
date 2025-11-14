package com.restaurante.cocina;

import com.restaurante.modelo.Orden;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Proxy para controlar el acceso a la cocina
 * Patrón Proxy con funcionalidad de caché
 */
public class KitchenProxy implements KitchenInterface {
    private static KitchenProxy instance;
    private Kitchen realKitchen;
    
    // Caché para almacenar información de órdenes procesadas
    private Map<String, OrdenCacheInfo> cache;
    
    /**
     * Clase para almacenar información en caché
     */
    public static class OrdenCacheInfo {
        private String ordenId;
        private String estado;
        private double total;
        private int cantidadItems;
        private long timestampRecepcion;
        private String clienteId;
        
        public OrdenCacheInfo(Orden orden) {
            this.ordenId = orden.getId();
            this.estado = orden.getEstado().getNombreEstado();
            this.total = orden.getTotal();
            this.cantidadItems = orden.getItems().size();
            this.timestampRecepcion = System.currentTimeMillis();
            this.clienteId = orden.getClienteId();
        }
        
        // Getters
        public String getOrdenId() { return ordenId; }
        public String getEstado() { return estado; }
        public double getTotal() { return total; }
        public int getCantidadItems() { return cantidadItems; }
        public long getTimestampRecepcion() { return timestampRecepcion; }
        public String getClienteId() { return clienteId; }
        
        public void actualizarEstado(String nuevoEstado) {
            this.estado = nuevoEstado;
        }
    }

    private KitchenProxy() {
        this.realKitchen = Kitchen.getInstance();
        this.cache = new ConcurrentHashMap<>();
    }

    public static synchronized KitchenProxy getInstance() {
        if (instance == null) {
            instance = new KitchenProxy();
        }
        return instance;
    }

    @Override
    public void receiveOrder(Orden orden) {
        // Validaciones antes de enviar a la cocina real
        if (orden == null) {
            throw new IllegalArgumentException("La orden no puede ser nula");
        }
        if (orden.getItems().isEmpty()) {
            throw new IllegalArgumentException("La orden debe tener al menos un item");
        }
        
        String ordenId = orden.getId();
        
        // Verificar si la orden ya está en caché (evitar duplicados)
        if (cache.containsKey(ordenId)) {
            System.out.println("[Proxy] Orden #" + ordenId + " ya está en caché. Estado: " + 
                             cache.get(ordenId).getEstado());
            return;
        }
        
        // Log de acceso
        System.out.println("[Proxy] Validando y enviando orden #" + ordenId + " a cocina");
        
        // Guardar en caché antes de procesar
        cache.put(ordenId, new OrdenCacheInfo(orden));
        System.out.println("[Proxy] Orden #" + ordenId + " guardada en caché");
        
        // Delegar a la cocina real
        realKitchen.receiveOrder(orden);
    }
    
    /**
     * Actualiza el estado de una orden en el caché
     */
    public void actualizarEstadoEnCache(String ordenId, String nuevoEstado) {
        OrdenCacheInfo info = cache.get(ordenId);
        if (info != null) {
            info.actualizarEstado(nuevoEstado);
            System.out.println("[Proxy] Estado actualizado en caché para orden #" + ordenId + ": " + nuevoEstado);
        }
    }
    
    /**
     * Obtiene información de una orden desde el caché
     */
    public OrdenCacheInfo obtenerDelCache(String ordenId) {
        return cache.get(ordenId);
    }
    
    /**
     * Obtiene todas las órdenes en caché
     */
    public Map<String, OrdenCacheInfo> obtenerCacheCompleto() {
        return new ConcurrentHashMap<>(cache);
    }
    
    /**
     * Limpia el caché (útil para mantenimiento)
     */
    public void limpiarCache() {
        int tamañoAnterior = cache.size();
        cache.clear();
        System.out.println("[Proxy] Caché limpiado. Se eliminaron " + tamañoAnterior + " entradas");
    }
    
    /**
     * Obtiene estadísticas del caché
     */
    public String obtenerEstadisticasCache() {
        long totalOrdenes = cache.size();
        long ordenesPendientes = cache.values().stream()
            .filter(info -> info.getEstado().equals("PENDIENTE") || 
                           info.getEstado().equals("EN_PREPARACION"))
            .count();
        long ordenesListas = cache.values().stream()
            .filter(info -> info.getEstado().equals("LISTO"))
            .count();
        long ordenesEntregadas = cache.values().stream()
            .filter(info -> info.getEstado().equals("ENTREGADO"))
            .count();
        
        return String.format(
            "[Proxy Cache Stats] Total: %d | Pendientes: %d | Listas: %d | Entregadas: %d",
            totalOrdenes, ordenesPendientes, ordenesListas, ordenesEntregadas
        );
    }

    public Kitchen getRealKitchen() {
        return realKitchen;
    }
}

