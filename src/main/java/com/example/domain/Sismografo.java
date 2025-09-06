package com.example.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "sismografo")
public class Sismografo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaAdquisicion;
    private String identificadorSismografo;
    private String nroSerie;

    @ManyToOne
    @JoinColumn(name = "estado_actual_id")
    private Estado estadoActual;

    @ManyToOne
    @JoinColumn(name = "estacion_id")
    private EstacionSismologica estacionSismologica;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "sismografo_id")
    private List<CambioEstado> cambiosEstado = new ArrayList<>();

    public Sismografo(){}
    // getters/setters
    public Long getId(){return id;}
    public String getIdentificadorSismografo(){return identificadorSismografo;}
    public void setIdentificadorSismografo(String s){this.identificadorSismografo = s;}
}
