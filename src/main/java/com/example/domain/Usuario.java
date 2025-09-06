package com.example.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreUsuario;
    private String contrasena;

    @OneToOne
    @JoinColumn(name = "empleado_id")
    private Empleado empleado;

    public Usuario(){}
    public Usuario(String nombreUsuario, String contrasena, Empleado empleado){
        this.nombreUsuario = nombreUsuario; this.contrasena = contrasena; this.empleado = empleado;
    }

    // getters/setters
    public Long getId(){ return id; }
    public String getNombreUsuario(){ return nombreUsuario; }
    public void setNombreUsuario(String s){ this.nombreUsuario = s; }
    public String getContrasena(){ return contrasena; }
    public void setContrasena(String s){ this.contrasena = s; }
    public Empleado getEmpleado(){ return empleado; }
    public void setEmpleado(Empleado e){ this.empleado = e; }
}
