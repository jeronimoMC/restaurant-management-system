package com.restaurante.cocina;

import com.restaurante.modelo.Orden;
import com.restaurante.modelo.OrdenMemento;
import com.restaurante.admin.OrderHistory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Gestor centralizado de todas las órdenes del sistema.
 * 
 * <p>Implementa el patrón Singleton para garantizar que solo existe una
 * instancia del gestor en toda la aplicación, asegurando consistencia
 * en el manejo de órdenes.
 * 
 * <p>Responsabilidades:
 * <ul>
 *   <li>Crear nuevas órdenes</li>
 *   <li>Enviar órdenes a la cocina mediante el patrón Command</li>
 *   <li>Consultar órdenes por estado (pendientes, listas)</li>
 *   <li>Gestionar el historial de órdenes entregadas (patrón Memento)</li>
 *   <li>Proporcionar acceso al caché del proxy</li>
 * </ul>
 * 
 * <p>Este gestor actúa como punto central de coordinación entre los diferentes
 * componentes del sistema (cliente, cocina, admin) y mantiene la integridad
 * de los datos de las órdenes.
 * 
 * @author Sistema Restaurante
 * @version 1.0
 * @see Orden
 * @see PlaceOrderCommand
 * @see KitchenProxy
 * @see OrderHistory
 */
public class OrderManager {
    
    /** Instancia única del gestor (Singleton) */
    private static OrderManager instance;
    
    /** Lista de todas las órdenes del sistema */
    private final List<Orden> ordenes;
    
    /** Invocador de comandos para enviar órdenes a la cocina */
    private final CommandInvoker invoker;
    
    /** Historial de órdenes entregadas (patrón Memento) */
    private final OrderHistory history;
    
    /** Constantes para nombres de estados */
    private static final String ESTADO_PENDIENTE = "PENDIENTE";
    private static final String ESTADO_EN_PREPARACION = "EN_PREPARACION";
    private static final String ESTADO_LISTO = "LISTO";

    /**
     * Constructor privado para implementar el patrón Singleton.
     * 
     * <p>Inicializa las estructuras de datos necesarias para gestionar órdenes.
     */
    private OrderManager() {
        this.ordenes = new ArrayList<>();
        this.invoker = new CommandInvoker();
        this.history = new OrderHistory();
    }

    /**
     * Obtiene la instancia única del gestor de órdenes (Singleton).
     * 
     * <p>Si la instancia no existe, la crea de forma thread-safe.
     * 
     * @return Instancia única del OrderManager
     */
    public static synchronized OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    /**
     * Crea una nueva orden para un cliente.
     * 
     * <p>La orden se crea con estado inicial PENDIENTE y se agrega
     * a la lista de órdenes del sistema.
     * 
     * @param clienteId Identificador del cliente (no puede ser null o vacío)
     * @return Nueva orden creada
     * @throws IllegalArgumentException si el clienteId es null o vacío
     */
    public Orden createOrder(String clienteId) {
        if (clienteId == null || clienteId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del cliente no puede ser nulo o vacío");
        }
        
        Orden orden = new Orden(clienteId);
        ordenes.add(orden);
        return orden;
    }

    /**
     * Envía una orden a la cocina para su preparación.
     * 
     * <p>Utiliza el patrón Command para encapsular la acción de enviar
     * la orden. La orden pasa por el Proxy de la cocina que valida
     * y guarda en caché antes de llegar a la cocina real.
     * 
     * @param orden Orden a enviar a la cocina (no puede ser null)
     * @throws IllegalArgumentException si la orden es null
     * @see PlaceOrderCommand
     * @see KitchenProxy
     */
    public void sendOrderToKitchen(Orden orden) {
        if (orden == null) {
            throw new IllegalArgumentException("La orden no puede ser nula");
        }
        
        PlaceOrderCommand command = new PlaceOrderCommand(orden, KitchenProxy.getInstance());
        invoker.addCommand(command);
        invoker.executeAll();
    }

    /**
     * Obtiene todas las órdenes que están pendientes o en preparación.
     * 
     * <p>Retorna una copia de la lista para evitar modificaciones externas.
     * 
     * @return Lista de órdenes pendientes o en preparación (nunca null)
     */
    public List<Orden> getOrdenesPendientes() {
        return ordenes.stream()
                .filter(o -> {
                    String estado = o.getEstado().getNombreEstado();
                    return ESTADO_PENDIENTE.equals(estado) || 
                           ESTADO_EN_PREPARACION.equals(estado);
                })
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todas las órdenes que están listas para ser entregadas.
     * 
     * <p>Retorna una copia de la lista para evitar modificaciones externas.
     * 
     * @return Lista de órdenes listas (nunca null)
     */
    public List<Orden> getOrdenesListas() {
        return ordenes.stream()
                .filter(o -> ESTADO_LISTO.equals(o.getEstado().getNombreEstado()))
                .collect(Collectors.toList());
    }

    /**
     * Busca una orden por su identificador único.
     * 
     * @param id Identificador de la orden a buscar (no puede ser null)
     * @return La orden encontrada, o null si no existe
     */
    public Orden getOrdenById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        
        return ordenes.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Marca una orden como entregada y la guarda en el historial.
     * 
     * <p>Este método:
     * <ol>
     *   <li>Cambia el estado de la orden a ENTREGADO</li>
     *   <li>Actualiza el caché del proxy con el nuevo estado</li>
     *   <li>Guarda un memento de la orden en el historial</li>
     * </ol>
     * 
     * @param ordenId Identificador de la orden a marcar como entregada
     * @throws IllegalArgumentException si el ordenId es null o vacío
     */
    public void marcarOrdenComoEntregada(String ordenId) {
        if (ordenId == null || ordenId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la orden no puede ser nulo o vacío");
        }
        
        Orden orden = getOrdenById(ordenId);
        if (orden == null) {
            throw new IllegalArgumentException("No se encontró una orden con el ID: " + ordenId);
        }
        
        orden.siguienteEstado(); // Cambia a ENTREGADO
        
        // Actualizar caché del proxy
        KitchenProxy proxy = KitchenProxy.getInstance();
        proxy.actualizarEstadoEnCache(ordenId, orden.getEstado().getNombreEstado());
        
        // Guardar en historial usando Memento
        history.add(orden.createMemento());
    }
    
    /**
     * Obtiene estadísticas del caché del proxy de la cocina.
     * 
     * <p>Las estadísticas incluyen:
     * <ul>
     *   <li>Total de órdenes en caché</li>
     *   <li>Cantidad de órdenes pendientes</li>
     *   <li>Cantidad de órdenes listas</li>
     *   <li>Cantidad de órdenes entregadas</li>
     * </ul>
     * 
     * @return String con las estadísticas del caché
     */
    public String obtenerEstadisticasCache() {
        return KitchenProxy.getInstance().obtenerEstadisticasCache();
    }
    
    /**
     * Obtiene información de una orden específica desde el caché del proxy.
     * 
     * <p>El caché contiene información rápida sobre las órdenes procesadas,
     * incluyendo estado, total, cantidad de items, etc.
     * 
     * @param ordenId Identificador de la orden a consultar
     * @return Información de la orden desde el caché, o null si no existe
     */
    public KitchenProxy.OrdenCacheInfo obtenerInfoCache(String ordenId) {
        if (ordenId == null || ordenId.trim().isEmpty()) {
            return null;
        }
        return KitchenProxy.getInstance().obtenerDelCache(ordenId);
    }

    /**
     * Obtiene el historial completo de órdenes entregadas.
     * 
     * <p>El historial utiliza el patrón Memento para almacenar snapshots
     * de las órdenes cuando son entregadas.
     * 
     * @return Lista de mementos de órdenes entregadas (nunca null)
     * @see OrdenMemento
     */
    public List<OrdenMemento> getHistorial() {
        return history.getAll();
    }

    /**
     * Obtiene todas las órdenes del sistema.
     * 
     * <p>Retorna una copia inmutable de la lista para evitar modificaciones externas.
     * 
     * @return Lista inmutable de todas las órdenes (nunca null)
     */
    public List<Orden> getAllOrdenes() {
        return Collections.unmodifiableList(new ArrayList<>(ordenes));
    }
}

