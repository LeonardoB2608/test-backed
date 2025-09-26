package com.encuestas.service;

import java.util.List;

import com.encuestas.entity.EncuestaEntity;
import com.encuestas.entity.PreguntaEntity;
import com.encuestas.repository.EncuestaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EncuestaService {

    @Inject
    EncuestaRepository repository;

    // Crear encuesta
    @Transactional
    public EncuestaEntity crearEncuesta(EncuestaEntity encuesta) {
        repository.persistAndFlush(encuesta);
        return repository.findById(encuesta.id);
    }

    // Listar encuestas
    public List<EncuestaEntity> listarEncuestas() {
        return repository.listAll();
    }

    // Buscar por ID
    public EncuestaEntity buscarPorId(Long id) {
        return repository.findById(id);
    }

    // Actualizar encuesta
    @Transactional
    public EncuestaEntity actualizarEncuesta(Long id, EncuestaEntity nuevaEncuesta) {
        EncuestaEntity encuestaExistente = repository.findById(id);
        if (encuestaExistente == null) return null;

        encuestaExistente.titulo = nuevaEncuesta.titulo;
        encuestaExistente.preguntas.clear();
        if (nuevaEncuesta.preguntas != null) {
            encuestaExistente.preguntas.addAll(nuevaEncuesta.preguntas);
        }

        repository.persistAndFlush(encuestaExistente);
        return repository.findById(encuestaExistente.id);
    }

    // Eliminar encuesta
    @Transactional
    public boolean eliminarEncuesta(Long id) {
        return repository.deleteById(id);
    }
}
