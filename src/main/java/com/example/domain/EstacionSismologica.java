package com.example.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "estacion_sismologica")
public class EstacionSismologica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigoEstacion;
    private String documentoCertificacionAdq;
    private LocalDateTime fechaSolicitudCertificacion;
    private Double latitud;
    private Double longitud;
    private String nombre;
    private String nroCertificacionAdquisicion;

    @OneToMany(mappedBy = "estacionSismologica", cascade = CascadeType.ALL)
    private List<Sismografo> sismografos = new ArrayList<>();

    public EstacionSismologica(){}
    // getters/setters
    public Long getId(){ return id; }
    public String getCodigoEstacion(){ return codigoEstacion; }
    public void setCodigoEstacion(String c){ this.codigoEstacion = c; }
    public String getNombre(){ return nombre; }
    public void setNombre(String n){ this.nombre = n; }
}
