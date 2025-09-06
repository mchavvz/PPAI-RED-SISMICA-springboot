package com.example.controller;

import com.example.domain.OrdenDeInspeccion;
import com.example.service.GestorCierreDeInspeccion;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {

    private final GestorCierreDeInspeccion gestor;

    public OrdenController(GestorCierreDeInspeccion gestor) {
        this.gestor = gestor;
    }

    @GetMapping
    public List<OrdenDeInspeccion> getAllOrdenes() {
        return gestor.getAllOrdenes();
    }

    @GetMapping("/{id}")
    public OrdenDeInspeccion getOrden(@PathVariable Long id) {
        return gestor.getOrdenById(id);
    }

    @PostMapping("/{id}/cerrar")
    public OrdenDeInspeccion cerrarOrden(
            @PathVariable Long id,
            @RequestParam String fechaCierre,
            @RequestParam String estadoCierre,
            @RequestParam Long empleadoId
    ) {
        return gestor.cerrarOrden(id, LocalDateTime.parse(fechaCierre), estadoCierre, empleadoId);
    }
}
