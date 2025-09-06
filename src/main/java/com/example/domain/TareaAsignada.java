package com.example.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tarea_asignada")
public class TareaAsignada {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String comentario;
    private LocalDateTime fechaHoraRealizacion;
    private boolean finalizada;

    public TareaAsignada(){}
    public TareaAsignada(String comentario){ this.comentario = comentario; this.finalizada = false; }

    // getters/setters
    public Long getId(){ return id; }
    public String getComentario(){ return comentario; }
    public void setComentario(String c){ this.comentario = c; }
    public LocalDateTime getFechaHoraRealizacion(){ return fechaHoraRealizacion; }
    public void setFechaHoraRealizacion(LocalDateTime dt){ this.fechaHoraRealizacion = dt; }
    public boolean isFinalizada(){ return finalizada; }
    public void setFinalizada(boolean f){ this.finalizada = f; }
}
