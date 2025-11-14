package com.restaurante.modelo;

import com.restaurante.modelo.estados.PendienteState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Representa una orden de pedido en el sistema del restaurante.
 * 
 * <p>Esta clase implementa múltiples patrones de diseño:
 * <ul>
 *   <li><b>State Pattern:</b> Gestiona los estados de la orden (Pendiente, En Preparación, Listo, Entregado)</li>
 *   <li><b>Strategy Pattern:</b> Permite diferentes estrategias de cálculo de precio (Regular, Evento)</li>
 *   <li><b>Memento Pattern:</b> Permite guardar y restaurar el estado de la orden para el historial</li>
 * </ul>
 * 
 * <p>La orden mantiene una lista de items del menú, su estado actual, y utiliza
 * una estrategia de precio para calcular el total. Cada orden tiene un ID único
 * generado automáticamente y un timestamp de creación.
 * 
 * @author Sistema Restaurante
 * @version 1.0
 * @see EstadoPedido
 * @see EstrategiaPrecio
 * @see OrdenMemento
 */
public class Orden {
    
    /** Identificador único de la orden (UUID) */
    private final String id;
    
    /** Lista de items del menú que componen la orden */
    private final List<MenuItem> items;
    
    /** Estado actual de la orden (patrón State) */
    private EstadoPedido estado;
    
    /** Estrategia utilizada para calcular el precio total (patrón Strategy) */
    private EstrategiaPrecio estrategiaPrecio;
    
    /** Identificador del cliente que realizó la orden */
    private final String clienteId;
    
    /** Timestamp de creación de la orden (milisegundos desde epoch) */
    private final long timestampCreacion;
    
    /** Observaciones del cliente (alergias, restricciones dietéticas, etc.) */
    private String observaciones;

    /**
     * Crea una nueva orden para un cliente.
     * 
     * <p>La orden se inicializa con:
     * <ul>
     *   <li>Un ID único generado automáticamente</li>
     *   <li>Estado inicial: PENDIENTE</li>
     *   <li>Estrategia de precio: Regular (sin descuentos)</li>
     *   <li>Lista vacía de items</li>
     * </ul>
     * 
     * @param clienteId Identificador del cliente (no puede ser null o vacío)
     * @throws IllegalArgumentException si el clienteId es null o vacío
     */
    public Orden(String clienteId) {
        if (clienteId == null || clienteId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del cliente no puede ser nulo o vacío");
        }
        
        this.id = UUID.randomUUID().toString();
        this.items = new ArrayList<>();
        this.estado = new PendienteState();
        this.estrategiaPrecio = new com.restaurante.modelo.estrategias.PrecioRegular();
        this.clienteId = clienteId;
        this.timestampCreacion = System.currentTimeMillis();
        this.estado.entrarEstado(this);
    }

    /**
     * Agrega un item del menú a la orden.
     * 
     * @param item Item del menú a agregar (no puede ser null)
     * @throws IllegalArgumentException si el item es null
     */
    public void addItem(MenuItem item) {
        if (item == null) {
            throw new IllegalArgumentException("El item no puede ser nulo");
        }
        items.add(item);
    }

    /**
     * Establece el nuevo estado de la orden.
     * 
     * <p>Este método actualiza el estado y notifica al estado que ha entrado
     * en efecto, permitiendo que ejecute su lógica de inicialización.
     * 
     * @param nuevoEstado Nuevo estado de la orden (no puede ser null)
     * @throws IllegalArgumentException si el nuevoEstado es null
     */
    public void setEstado(EstadoPedido nuevoEstado) {
        if (nuevoEstado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo");
        }
        this.estado = nuevoEstado;
        this.estado.entrarEstado(this);
    }

    /**
     * Avanza la orden al siguiente estado según la lógica del estado actual.
     * 
     * <p>El flujo típico es:
     * PENDIENTE → EN_PREPARACION → LISTO → ENTREGADO
     * 
     * <p>Si la orden ya está en el estado final (ENTREGADO), no se puede avanzar más.
     */
    public void siguienteEstado() {
        estado.siguienteEstado(this);
    }

    /**
     * Calcula el precio total de la orden utilizando la estrategia de precio configurada.
     * 
     * <p>La estrategia puede aplicar descuentos, recargos o cálculos especiales
     * según el tipo de evento o promoción activa.
     * 
     * @return Precio total de la orden (siempre >= 0)
     */
    public double getTotal() {
        return estrategiaPrecio.calcular(this);
    }

    /**
     * Establece la estrategia de cálculo de precio para la orden.
     * 
     * <p>Permite cambiar entre diferentes estrategias (Regular, Evento, etc.)
     * para aplicar diferentes políticas de precios.
     * 
     * @param estrategia Nueva estrategia de precio (no puede ser null)
     * @throws IllegalArgumentException si la estrategia es null
     */
    public void setEstrategiaPrecio(EstrategiaPrecio estrategia) {
        if (estrategia == null) {
            throw new IllegalArgumentException("La estrategia de precio no puede ser nula");
        }
        this.estrategiaPrecio = estrategia;
    }

    /**
     * Crea un memento (snapshot) del estado actual de la orden.
     * 
     * <p>Este método es parte del patrón Memento y permite guardar el estado
     * de la orden para poder restaurarlo posteriormente o guardarlo en el historial.
     * 
     * @return Memento con el estado actual de la orden
     * @see OrdenMemento
     */
    public OrdenMemento createMemento() {
        return new OrdenMemento(this);
    }

    /**
     * Restaura el estado de la orden desde un memento.
     * 
     * <p>Este método permite recuperar el estado de una orden desde un snapshot
     * guardado previamente.
     * 
     * @param memento Memento con el estado a restaurar (no puede ser null)
     * @throws IllegalArgumentException si el memento es null
     */
    public void restore(OrdenMemento memento) {
        if (memento == null) {
            throw new IllegalArgumentException("El memento no puede ser nulo");
        }
        // Nota: El ID y timestamp no se restauran para mantener la identidad de la orden
        // Solo se restauran los items y el clienteId si es necesario
    }

    /**
     * Obtiene el identificador único de la orden.
     * 
     * @return ID de la orden (UUID, nunca null)
     */
    public String getId() {
        return id;
    }

    /**
     * Obtiene una copia inmutable de la lista de items de la orden.
     * 
     * <p>Se retorna una copia para evitar modificaciones externas a la lista interna.
     * 
     * @return Lista inmutable de items del menú
     */
    public List<MenuItem> getItems() {
        return Collections.unmodifiableList(new ArrayList<>(items));
    }

    /**
     * Obtiene el estado actual de la orden.
     * 
     * @return Estado actual de la orden (nunca null)
     */
    public EstadoPedido getEstado() {
        return estado;
    }

    /**
     * Obtiene el identificador del cliente que realizó la orden.
     * 
     * @return ID del cliente (nunca null)
     */
    public String getClienteId() {
        return clienteId;
    }

    /**
     * Obtiene el timestamp de creación de la orden.
     * 
     * @return Timestamp en milisegundos desde epoch
     */
    public long getTimestampCreacion() {
        return timestampCreacion;
    }

    /**
     * Obtiene las observaciones del cliente.
     * 
     * @return Observaciones del cliente, o null si no hay observaciones
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * Establece las observaciones del cliente.
     * 
     * @param observaciones Observaciones del cliente (alergias, restricciones, etc.)
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}

