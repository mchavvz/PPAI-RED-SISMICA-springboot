package com.example.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "rol")
public class Rol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombreRol;
    private String descripcionRol;

    public Rol(){}
    public Rol(String nombreRol, String descripcionRol){
        this.nombreRol = nombreRol;
        this.descripcionRol = descripcionRol;
    }

    // getters/setters
    public Long getId(){ return id; }
    public String getNombreRol(){ return nombreRol; }
    public void setNombreRol(String r){ this.nombreRol = r; }
    public String getDescripcionRol(){ return descripcionRol; }
    public void setDescripcionRol(String d){ this.descripcionRol = d; }

    public boolean esResponsableDeReparacion(){
        return nombreRol != null && nombreRol.equalsIgnoreCase("responsable de reparación");
    }
}
