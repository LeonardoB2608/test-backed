// src/main/java/com/encuestas/model/Pregunta.java
package com.encuestas.model;

import java.util.List;

public class Pregunta {
    private String id;
    private String texto;
    private List<Respuesta> respuestas;

    public Pregunta() {}

    public Pregunta(String id, String texto, List<Respuesta> respuestas) {
        this.id = id;
        this.texto = texto;
        this.respuestas = respuestas;
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public List<Respuesta> getRespuestas() { return respuestas; }
    public void setRespuestas(List<Respuesta> respuestas) { this.respuestas = respuestas; }
}
