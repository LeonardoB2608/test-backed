// EncuestaDTO.java
package com.encuestas.dto;

import com.encuestas.model.Pregunta;
import java.util.List;

public class EncuestaDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private List<Pregunta> preguntas;

    public EncuestaDTO() {}

    public EncuestaDTO(String id, String titulo, String descripcion, List<Pregunta> preguntas) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.preguntas = preguntas;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public List<Pregunta> getPreguntas() { return preguntas; }
    public void setPreguntas(List<Pregunta> preguntas) { this.preguntas = preguntas; }
}
