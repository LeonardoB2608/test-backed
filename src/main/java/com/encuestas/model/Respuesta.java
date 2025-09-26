// src/main/java/com/encuestas/model/Respuesta.java
package com.encuestas.model;

public class Respuesta {
    private String id;
    private String valor;

    public Respuesta() {}

    public Respuesta(String id, String valor) {
        this.id = id;
        this.valor = valor;
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }
}
