// RespuestaUsuario.java
package com.encuestas.model;

public class RespuestaUsuario {
    private String encuestaId;
    private String preguntaId;
    private String respuestaId;

    public RespuestaUsuario() {}

    public RespuestaUsuario(String encuestaId, String preguntaId, String respuestaId) {
        this.encuestaId = encuestaId;
        this.preguntaId = preguntaId;
        this.respuestaId = respuestaId;
    }

    public String getEncuestaId() { return encuestaId; }
    public void setEncuestaId(String encuestaId) { this.encuestaId = encuestaId; }
    public String getPreguntaId() { return preguntaId; }
    public void setPreguntaId(String preguntaId) { this.preguntaId = preguntaId; }
    public String getRespuestaId() { return respuestaId; }
    public void setRespuestaId(String respuestaId) { this.respuestaId = respuestaId; }
}
