package com.example.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "motivo_tipo")
public class MotivoTipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;

    public MotivoTipo() {}
    public MotivoTipo(String descripcion) { this.descripcion = descripcion; }

    // getters / setters
    public Long getId() { return id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
