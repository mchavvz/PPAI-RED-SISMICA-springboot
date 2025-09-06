package com.example.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "empleado")
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;
    private String mail;
    private String telefono;

    @ManyToOne
    @JoinColumn(name = "rol_id")
    private Rol rol;

    public Empleado(){}
    public Empleado(String nombre, String apellido, String mail, String telefono, Rol rol){
        this.nombre = nombre; this.apellido = apellido; this.mail = mail; this.telefono = telefono; this.rol = rol;
    }

    // getters/setters
    public Long getId(){ return id; }
    public String getNombre(){ return nombre; }
    public void setNombre(String n){ this.nombre = n; }
    public String getApellido(){ return apellido; }
    public void setApellido(String a){ this.apellido = a; }
    public String getMail(){ return mail; }
    public void setMail(String m){ this.mail = m; }
    public String getTelefono(){ return telefono; }
    public void setTelefono(String t){ this.telefono = t; }
    public Rol getRol(){ return rol; }
    public void setRol(Rol r){ this.rol = r; }

    public boolean esResponsableDeReparacion() {
        return rol != null && rol.esResponsableDeReparacion();
    }

    public String getNombreCompleto() {
        return (nombre == null ? "" : nombre) + " " + (apellido == null ? "" : apellido);
    }
}
