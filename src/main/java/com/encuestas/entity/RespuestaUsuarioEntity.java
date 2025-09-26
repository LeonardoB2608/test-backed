package com.encuestas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class RespuestaUsuarioEntity {
    @Id @GeneratedValue
    public Long id;

    public String encuestaId;
    public String preguntaId;
    public String opcionId;

    // Constructor vacío
    public RespuestaUsuarioEntity() {}

    // Constructor práctico
    public RespuestaUsuarioEntity(String encuestaId, String preguntaId, String opcionId) {
        this.encuestaId = encuestaId;
        this.preguntaId = preguntaId;
        this.opcionId = opcionId;
    }
}
