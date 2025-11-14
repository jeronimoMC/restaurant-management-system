package com.restaurante.service;

import com.restaurante.cocina.KitchenProxy;
import com.restaurante.cocina.OrderManager;
import com.restaurante.dto.MenuItemDTO;
import com.restaurante.dto.OrdenDTO;
import com.restaurante.modelo.ExtraIngrediente;
import com.restaurante.modelo.MenuItem;
import com.restaurante.modelo.Orden;
import com.restaurante.modelo.OrdenMemento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio que gestiona las operaciones relacionadas con órdenes.
 * 
 * <p>Este servicio actúa como capa de negocio entre los controladores REST
 * y el OrderManager, proporcionando funcionalidades de alto nivel para:
 * <ul>
 *   <li>Crear órdenes con items del menú y extras (usando patrón Decorator)</li>
 *   <li>Consultar órdenes por estado</li>
 *   <li>Gestionar el ciclo de vida de las órdenes</li>
 *   <li>Convertir entre entidades de dominio y DTOs</li>
 *   <li>Acceder al historial de órdenes</li>
 * </ul>
 * 
 * <p>Utiliza el patrón Decorator para agregar ingredientes extra a los items
 * del menú sin modificar su estructura original.
 * 
 * @author Sistema Restaurante
 * @version 1.0
 * @see OrderManager
 * @see ExtraIngrediente
 */
@Service
public class OrdenService {
    
    /** Constantes para tipos de extras disponibles */
    private static final String EXTRA_QUESO = "QUESO";
    private static final String EXTRA_TOCINO = "TOCINO";
    private static final double PRECIO_EXTRA_QUESO = 2.0;
    private static final double PRECIO_EXTRA_TOCINO = 3.0;
    
    /** Servicio para gestionar el menú */
    @Autowired
    private MenuService menuService;
    
    /** Gestor centralizado de órdenes (Singleton) */
    private final OrderManager orderManager;

    /**
     * Constructor que inicializa el servicio.
     * 
     * <p>Obtiene la instancia única del OrderManager para gestionar las órdenes.
     */
    public OrdenService() {
        this.orderManager = OrderManager.getInstance();
    }

    /**
     * Crea una nueva orden para un cliente con los items especificados.
     * 
     * <p>Este método:
     * <ol>
     *   <li>Crea una nueva orden para el cliente</li>
     *   <li>Agrega los items del menú solicitados</li>
     *   <li>Aplica los extras solicitados usando el patrón Decorator</li>
     *   <li>Agrega las observaciones del cliente (alergias, restricciones, etc.)</li>
     *   <li>Envía la orden a la cocina para su preparación</li>
     *   <li>Retorna un DTO con la información de la orden creada</li>
     * </ol>
     * 
     * <p>Los extras se aplican usando el patrón Decorator, envolviendo
     * el item original con decoradores que agregan funcionalidad (ingredientes extra).
     * 
     * @param clienteId Identificador del cliente (no puede ser null o vacío)
     * @param itemIds Lista de IDs de items del menú a incluir en la orden
     * @param extras Lista de extras a aplicar (QUESO, TOCINO, etc.)
     * @param observaciones Observaciones del cliente (alergias, restricciones dietéticas, etc.)
     * @return DTO con la información de la orden creada
     * @throws IllegalArgumentException si el clienteId es null o vacío, o si itemIds está vacía
     */
    public OrdenDTO crearOrden(String clienteId, List<String> itemIds, List<String> extras, String observaciones) {
        if (clienteId == null || clienteId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del cliente no puede ser nulo o vacío");
        }
        if (itemIds == null || itemIds.isEmpty()) {
            throw new IllegalArgumentException("La orden debe contener al menos un item");
        }
        
        Orden orden = orderManager.createOrder(clienteId);
        
        // Agregar items del menú a la orden
        for (String itemId : itemIds) {
            MenuItem item = menuService.getItemById(itemId);
            if (item != null) {
                MenuItem itemConExtras = item;
                
                // Aplicar extras usando patrón Decorator
                if (extras != null && !extras.isEmpty()) {
                    itemConExtras = aplicarExtras(itemConExtras, extras);
                }
                
                orden.addItem(itemConExtras);
            }
        }
        
        // Agregar observaciones del cliente si las hay
        if (observaciones != null && !observaciones.trim().isEmpty()) {
            orden.setObservaciones(observaciones.trim());
        }
        
        // Enviar orden a cocina para su preparación
        orderManager.sendOrderToKitchen(orden);
        
        return convertirADTO(orden);
    }

    /**
     * Aplica los extras solicitados a un item del menú usando el patrón Decorator.
     * 
     * <p>Cada extra envuelve el item anterior, creando una cadena de decoradores.
     * Por ejemplo: Item → ExtraQueso → ExtraTocino
     * 
     * @param item Item base al que se aplicarán los extras
     * @param extras Lista de extras a aplicar
     * @return Item decorado con los extras aplicados
     */
    private MenuItem aplicarExtras(MenuItem item, List<String> extras) {
        MenuItem itemDecorado = item;
        
        for (String extra : extras) {
            switch (extra) {
                case EXTRA_QUESO:
                    itemDecorado = new ExtraIngrediente(itemDecorado, "Queso", PRECIO_EXTRA_QUESO);
                    break;
                case EXTRA_TOCINO:
                    itemDecorado = new ExtraIngrediente(itemDecorado, "Tocino", PRECIO_EXTRA_TOCINO);
                    break;
                default:
                    // Ignorar extras desconocidos
                    break;
            }
        }
        
        return itemDecorado;
    }

    /**
     * Obtiene una orden por su ID.
     * 
     * @param ordenId Identificador de la orden
     * @return DTO de la orden, o null si no existe
     */
    public OrdenDTO obtenerOrdenPorId(String ordenId) {
        if (ordenId == null || ordenId.trim().isEmpty()) {
            return null;
        }
        
        Orden orden = orderManager.getOrdenById(ordenId);
        if (orden == null) {
            return null;
        }
        
        return convertirADTO(orden);
    }

    /**
     * Obtiene todas las órdenes que están pendientes o en preparación.
     * 
     * @return Lista de DTOs de órdenes pendientes (nunca null)
     */
    public List<OrdenDTO> obtenerOrdenesPendientes() {
        return orderManager.getOrdenesPendientes().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todas las órdenes que están listas para ser entregadas.
     * 
     * @return Lista de DTOs de órdenes listas (nunca null)
     */
    public List<OrdenDTO> obtenerOrdenesListas() {
        return orderManager.getOrdenesListas().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    /**
     * Marca una orden como lista para ser entregada.
     * 
     * <p>Este método:
     * <ol>
     *   <li>Cambia el estado de la orden a LISTO</li>
     *   <li>Actualiza el caché del proxy con el nuevo estado</li>
     * </ol>
     * 
     * <p>Cuando una orden está lista, los meseros son notificados automáticamente
     * mediante el patrón Observer.
     * 
     * @param ordenId Identificador de la orden a marcar como lista
     * @throws IllegalArgumentException si el ordenId es null o la orden no existe
     */
    public void marcarOrdenLista(String ordenId) {
        if (ordenId == null || ordenId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la orden no puede ser nulo o vacío");
        }
        
        Orden orden = orderManager.getOrdenById(ordenId);
        if (orden == null) {
            throw new IllegalArgumentException("No se encontró una orden con el ID: " + ordenId);
        }
        
        orden.siguienteEstado(); // Cambia a LISTO
        
        // Actualizar caché del proxy
        KitchenProxy proxy = KitchenProxy.getInstance();
        proxy.actualizarEstadoEnCache(ordenId, orden.getEstado().getNombreEstado());
        
        // Notificar a los meseros que la orden está lista (patrón Observer)
        com.restaurante.cocina.Kitchen kitchen = com.restaurante.cocina.Kitchen.getInstance();
        kitchen.notifyOrderReady(orden);
    }
    
    /**
     * Obtiene estadísticas del caché del proxy de la cocina.
     * 
     * <p>Las estadísticas incluyen información sobre el total de órdenes
     * en caché y su distribución por estado.
     * 
     * @return String con las estadísticas del caché
     */
    public String obtenerEstadisticasCache() {
        return orderManager.obtenerEstadisticasCache();
    }
    
    /**
     * Obtiene información de una orden específica desde el caché del proxy.
     * 
     * <p>El caché proporciona acceso rápido a información de órdenes procesadas
     * sin necesidad de acceder a la cocina real.
     * 
     * @param ordenId Identificador de la orden a consultar
     * @return Información de la orden desde el caché, o null si no existe
     */
    public KitchenProxy.OrdenCacheInfo obtenerInfoCache(String ordenId) {
        if (ordenId == null || ordenId.trim().isEmpty()) {
            return null;
        }
        return orderManager.obtenerInfoCache(ordenId);
    }

    /**
     * Marca una orden como entregada y la guarda en el historial.
     * 
     * <p>Este método delega al OrderManager que se encarga de:
     * <ol>
     *   <li>Cambiar el estado a ENTREGADO</li>
     *   <li>Actualizar el caché</li>
     *   <li>Guardar un memento en el historial</li>
     * </ol>
     * 
     * @param ordenId Identificador de la orden a marcar como entregada
     * @throws IllegalArgumentException si el ordenId es null o la orden no existe
     */
    public void marcarOrdenEntregada(String ordenId) {
        if (ordenId == null || ordenId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la orden no puede ser nulo o vacío");
        }
        orderManager.marcarOrdenComoEntregada(ordenId);
    }

    /**
     * Obtiene el historial completo de órdenes entregadas.
     * 
     * <p>El historial utiliza el patrón Memento para almacenar snapshots
     * de las órdenes cuando son entregadas, permitiendo consultas históricas
     * sin afectar las órdenes activas.
     * 
     * @return Lista de DTOs con el historial de órdenes entregadas (nunca null)
     * @see OrdenMemento
     */
    public List<OrdenDTO> obtenerHistorial() {
        List<OrdenMemento> mementos = orderManager.getHistorial();
        List<OrdenDTO> historialDTO = new ArrayList<>();
        
        for (OrdenMemento memento : mementos) {
            OrdenDTO dto = convertirMementoADTO(memento);
            historialDTO.add(dto);
        }
        
        return Collections.unmodifiableList(historialDTO);
    }

    /**
     * Convierte una orden del dominio a un DTO para transferencia de datos.
     * 
     * <p>Este método encapsula la lógica de conversión entre la entidad de dominio
     * y el DTO utilizado en la capa de presentación.
     * 
     * @param orden Orden del dominio a convertir
     * @return DTO con la información de la orden
     */
    private OrdenDTO convertirADTO(Orden orden) {
        OrdenDTO dto = new OrdenDTO();
        dto.setId(orden.getId());
        dto.setClienteId(orden.getClienteId());
        dto.setEstado(orden.getEstado().getNombreEstado());
        dto.setTotal(orden.getTotal());
        dto.setTimestampCreacion(orden.getTimestampCreacion());
        dto.setObservaciones(orden.getObservaciones());
        
        // Convertir items del menú a DTOs
        List<MenuItemDTO> itemsDTO = orden.getItems().stream()
                .map(this::convertirItemADTO)
                .collect(Collectors.toList());
        dto.setItems(itemsDTO);
        
        return dto;
    }

    /**
     * Convierte un memento de orden a un DTO.
     * 
     * @param memento Memento con la información de la orden
     * @return DTO con la información del memento
     */
    private OrdenDTO convertirMementoADTO(OrdenMemento memento) {
        OrdenDTO dto = new OrdenDTO();
        dto.setId(memento.getId());
        dto.setClienteId(memento.getClienteId());
        dto.setEstado(memento.getEstadoNombre());
        dto.setTotal(memento.getTotal());
        dto.setTimestampCreacion(memento.getTimestampCreacion());
        dto.setObservaciones(memento.getObservaciones());
        
        // Convertir items del memento a DTOs
        List<MenuItemDTO> itemsDTO = memento.getItems().stream()
                .map(this::convertirItemADTO)
                .collect(Collectors.toList());
        dto.setItems(itemsDTO);
        
        return dto;
    }

    /**
     * Convierte un item del menú a un DTO.
     * 
     * @param item Item del menú a convertir
     * @return DTO con la información del item
     */
    private MenuItemDTO convertirItemADTO(MenuItem item) {
        MenuItemDTO itemDTO = new MenuItemDTO();
        itemDTO.setNombre(item.getNombre());
        itemDTO.setDescripcion(item.getDescripcion());
        itemDTO.setPrecio(item.getPrecio());
        return itemDTO;
    }
}
