package com.encuestas.service;

import com.encuestas.entity.RespuestaUsuarioEntity;
import com.encuestas.repository.RespuestaUsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.*;

@ApplicationScoped
public class ResultadoService {

    @Inject
    RespuestaUsuarioRepository repository;

    // Guardar una respuesta de usuario
    public void guardarRespuesta(RespuestaUsuarioEntity respuesta) {
        if (respuesta.encuestaId != null && respuesta.preguntaId != null && respuesta.opcionId != null) {
            repository.persist(respuesta);
            System.out.println("Respuesta guardada: " + respuesta);
        } else {
            System.out.println("No se puede guardar respuesta: campos incompletos");
        }
    }

    public Map<String, Map<String, Long>> calcularResultados(String encuestaId) {
        // Solo traer respuestas de esa encuesta desde la DB
        List<RespuestaUsuarioEntity> respuestas = repository.list(
                "encuestaId = ?1", encuestaId);

        Map<String, Map<String, Long>> estadisticas = new HashMap<>();

        for (RespuestaUsuarioEntity r : respuestas) {
            if (r.preguntaId != null && r.opcionId != null) {
                estadisticas
                        .computeIfAbsent(r.preguntaId, k -> new HashMap<>())
                        .merge(r.opcionId, 1L, Long::sum);
            }
        }

        System.out.println("Resultados calculados: " + estadisticas);
        return estadisticas;
    }

}
