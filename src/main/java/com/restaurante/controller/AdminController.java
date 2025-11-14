package com.restaurante.controller;

import com.restaurante.dto.CacheInfoDTO;
import com.restaurante.dto.MenuItemDTO;
import com.restaurante.dto.OrdenDTO;
import com.restaurante.service.MenuService;
import com.restaurante.service.OrdenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private MenuService menuService;

    @Autowired
    private OrdenService ordenService;

    @GetMapping("/historial")
    public ResponseEntity<List<OrdenDTO>> obtenerHistorial() {
        return ResponseEntity.ok(ordenService.obtenerHistorial());
    }

    @GetMapping("/menu")
    public ResponseEntity<List<MenuItemDTO>> obtenerMenu() {
        return ResponseEntity.ok(menuService.obtenerMenu());
    }

    @PutMapping("/menu")
    public ResponseEntity<Void> actualizarMenu(@RequestBody List<MenuItemDTO> menu) {
        menuService.actualizarMenu(menu);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/menu/item")
    public ResponseEntity<Void> agregarItem(@RequestBody MenuItemDTO item) {
        menuService.agregarItem(item.getId(), item.getNombre(), item.getDescripcion(), item.getPrecio(), item.getTipo());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/cache/estadisticas")
    public ResponseEntity<Map<String, String>> obtenerEstadisticasCache() {
        String stats = ordenService.obtenerEstadisticasCache();
        Map<String, String> response = new HashMap<>();
        response.put("estadisticas", stats);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/cache/orden/{ordenId}")
    public ResponseEntity<CacheInfoDTO> obtenerInfoCache(@PathVariable String ordenId) {
        com.restaurante.cocina.KitchenProxy.OrdenCacheInfo info = ordenService.obtenerInfoCache(ordenId);
        if (info == null) {
            return ResponseEntity.notFound().build();
        }
        
        CacheInfoDTO dto = new CacheInfoDTO(
            info.getOrdenId(),
            info.getEstado(),
            info.getTotal(),
            info.getCantidadItems(),
            info.getTimestampRecepcion(),
            info.getClienteId()
        );
        return ResponseEntity.ok(dto);
    }
}

