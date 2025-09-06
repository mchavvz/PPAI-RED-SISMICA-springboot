package com.example.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "motivo_fuera_servicio")
public class MotivoFueraServicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String comentario;

    @ManyToOne
    @JoinColumn(name = "motivo_tipo_id")
    private MotivoTipo motivoTipo;

    public MotivoFueraServicio() {}
    public MotivoFueraServicio(String comentario, MotivoTipo motivoTipo){
        this.comentario = comentario;
        this.motivoTipo = motivoTipo;
    }

    // getters / setters
    public Long getId(){ return id; }
    public String getComentario(){ return comentario; }
    public void setComentario(String comentario){ this.comentario = comentario; }
    public MotivoTipo getMotivoTipo(){ return motivoTipo; }
    public void setMotivoTipo(MotivoTipo motivoTipo){ this.motivoTipo = motivoTipo; }
}
