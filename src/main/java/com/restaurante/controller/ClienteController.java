package com.restaurante.controller;

import com.restaurante.dto.CrearOrdenDTO;
import com.restaurante.dto.MenuItemDTO;
import com.restaurante.dto.OrdenDTO;
import com.restaurante.service.MenuService;
import com.restaurante.service.OrdenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para las operaciones del cliente.
 * 
 * <p>Este controlador expone los endpoints necesarios para que los clientes
 * puedan interactuar con el sistema:
 * <ul>
 *   <li>Consultar el menú disponible</li>
 *   <li>Crear nuevas órdenes con items del menú y extras</li>
 * </ul>
 * 
 * <p>Todos los endpoints están configurados para permitir CORS desde cualquier origen,
 * facilitando el desarrollo del frontend.
 * 
 * @author Sistema Restaurante
 * @version 1.0
 * @see MenuService
 * @see OrdenService
 */
@RestController
@RequestMapping("/api/cliente")
@CrossOrigin(origins = "*")
public class ClienteController {

    /** Servicio para gestionar el menú */
    @Autowired
    private MenuService menuService;

    /** Servicio para gestionar las órdenes */
    @Autowired
    private OrdenService ordenService;

    /**
     * Obtiene el menú completo disponible para los clientes.
     * 
     * <p>Este endpoint retorna todos los items del menú que están disponibles
     * para ser ordenados, incluyendo platos, bebidas y postres.
     * 
     * @return ResponseEntity con la lista de items del menú (código 200 OK)
     */
    @GetMapping("/menu")
    public ResponseEntity<List<MenuItemDTO>> obtenerMenu() {
        List<MenuItemDTO> menu = menuService.obtenerMenu();
        return ResponseEntity.ok(menu);
    }

    /**
     * Crea una nueva orden para un cliente.
     * 
     * <p>Este endpoint permite a un cliente crear una orden especificando:
     * <ul>
     *   <li>Su identificador de cliente</li>
     *   <li>Los IDs de los items del menú que desea ordenar</li>
     *   <li>Los extras opcionales (queso, tocino, etc.)</li>
     * </ul>
     * 
     * <p>La orden se crea, se envía automáticamente a la cocina, y se retorna
     * la información completa de la orden creada incluyendo su ID único.
     * 
     * <p>Los extras se aplican usando el patrón Decorator, permitiendo
     * personalizar los items sin modificar su estructura original.
     * 
     * @param crearOrdenDTO DTO con la información para crear la orden
     * @return ResponseEntity con la orden creada (código 200 OK)
     * @throws IllegalArgumentException si los datos de la orden son inválidos
     */
    @PostMapping("/orden")
    public ResponseEntity<OrdenDTO> crearOrden(@RequestBody CrearOrdenDTO crearOrdenDTO) {
        if (crearOrdenDTO == null) {
            return ResponseEntity.badRequest().build();
        }
        
        try {
            OrdenDTO orden = ordenService.crearOrden(
                crearOrdenDTO.getClienteId(),
                crearOrdenDTO.getItemIds(),
                crearOrdenDTO.getExtras(),
                crearOrdenDTO.getObservaciones()
            );
            return ResponseEntity.ok(orden);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/orden/{ordenId}")
    public ResponseEntity<OrdenDTO> obtenerOrden(@PathVariable String ordenId) {
        try {
            OrdenDTO orden = ordenService.obtenerOrdenPorId(ordenId);
            if (orden == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(orden);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
