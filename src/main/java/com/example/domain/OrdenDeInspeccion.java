package com.example.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "orden_inspeccion")
public class OrdenDeInspeccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFinalizacion;
    private LocalDateTime fechaHoraCierre;
    private Integer numeroOrden;

    @ManyToOne
    @JoinColumn(name = "estacion_id")
    private EstacionSismologica estacionSismologica;

    @ManyToOne
    @JoinColumn(name = "empleado_id")
    private Empleado empleado;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "orden_id")
    private List<CambioEstado> cambiosEstado = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "orden_id")
    private List<TareaAsignada> tareasAsignadas = new ArrayList<>();

    public OrdenDeInspeccion(){}
    // getters/setters
    public Long getId(){ return id; }
    public List<CambioEstado> getCambiosEstado(){ return cambiosEstado; }
    public CambioEstado getUltimoCambioEstado(){
        if(cambiosEstado == null || cambiosEstado.isEmpty()) return null;
        return cambiosEstado.get(cambiosEstado.size()-1);
    }
    public void setFechaHoraCierre(LocalDateTime dt){ this.fechaHoraCierre = dt; }
}
