package com.example.service;

import com.example.domain.*;
import com.example.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class GestorCierreDeInspeccion {

    private final OrdenDeInspeccionRepository ordenRepo;
    private final EstadoRepository estadoRepo;
    private final EmpleadoRepository empleadoRepo;

    public GestorCierreDeInspeccion(
            OrdenDeInspeccionRepository ordenRepo,
            EstadoRepository estadoRepo,
            EmpleadoRepository empleadoRepo) {
        this.ordenRepo = ordenRepo;
        this.estadoRepo = estadoRepo;
        this.empleadoRepo = empleadoRepo;
    }

    @Transactional
    public OrdenDeInspeccion cerrarOrden(Long ordenId, LocalDateTime fechaCierre, String nombreEstadoCierre, Long empleadoResponsableId) {
        OrdenDeInspeccion orden = ordenRepo.findById(ordenId)
                .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada: " + ordenId));

        Empleado responsable = empleadoRepo.findById(empleadoResponsableId)
                .orElseThrow(() -> new IllegalArgumentException("Empleado no encontrado: " + empleadoResponsableId));

        Estado estadoCierre = estadoRepo.findByAmbitoAndNombreEstado("Orden de Inspeccion", nombreEstadoCierre)
                .orElseThrow(() -> new IllegalArgumentException("Estado cierre no encontrado: " + nombreEstadoCierre));

        CambioEstado ultimo = orden.getUltimoCambioEstado();
        if (ultimo != null) {
            ultimo.setFechaHoraFin(fechaCierre);
        }

        orden.setFechaHoraCierre(fechaCierre);

        CambioEstado nuevo = new CambioEstado(fechaCierre, estadoCierre, responsable);
        orden.getCambiosEstado().add(nuevo);

        return ordenRepo.save(orden);
    }

    public List<OrdenDeInspeccion> getAllOrdenes() {
        return ordenRepo.findAll();
    }

    public OrdenDeInspeccion getOrdenById(Long id) {
        return ordenRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));
    }

}
