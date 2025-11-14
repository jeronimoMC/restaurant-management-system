package com.restaurante.controller;

import com.restaurante.dto.OrdenDTO;
import com.restaurante.service.OrdenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cocina")
@CrossOrigin(origins = "*")
public class CocinaController {

    @Autowired
    private OrdenService ordenService;

    @GetMapping("/ordenes-pendientes")
    public ResponseEntity<List<OrdenDTO>> obtenerOrdenesPendientes() {
        return ResponseEntity.ok(ordenService.obtenerOrdenesPendientes());
    }

    @GetMapping("/ordenes-listas")
    public ResponseEntity<List<OrdenDTO>> obtenerOrdenesListas() {
        return ResponseEntity.ok(ordenService.obtenerOrdenesListas());
    }

    @PutMapping("/orden/{ordenId}/lista")
    public ResponseEntity<Void> marcarOrdenLista(@PathVariable String ordenId) {
        ordenService.marcarOrdenLista(ordenId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/orden/{ordenId}/entregada")
    public ResponseEntity<Void> marcarOrdenEntregada(@PathVariable String ordenId) {
        ordenService.marcarOrdenEntregada(ordenId);
        return ResponseEntity.ok().build();
    }
}

