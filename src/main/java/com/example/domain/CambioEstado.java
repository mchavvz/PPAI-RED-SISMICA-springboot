package com.example.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "cambio_estado")
public class CambioEstado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;

    @ManyToOne
    @JoinColumn(name = "estado_id")
    private Estado estado;

    @ManyToOne
    @JoinColumn(name = "responsable_inspeccion_id")
    private Empleado responsableInspeccion;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "cambio_estado_id")
    private List<MotivoFueraServicio> motivosFueraServicio = new ArrayList<>();

    public CambioEstado(){}
    public CambioEstado(LocalDateTime inicio, Estado estado, Empleado responsable){
        this.fechaHoraInicio = inicio;
        this.estado = estado;
        this.responsableInspeccion = responsable;
    }

    // getters/setters
    public Long getId(){ return id; }
    public LocalDateTime getFechaHoraInicio(){ return fechaHoraInicio; }
    public void setFechaHoraFin(LocalDateTime dt){ this.fechaHoraFin = dt; }
}
