package com.encuestas.repository;

import com.encuestas.entity.RespuestaUsuarioEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RespuestaUsuarioRepository implements PanacheRepository<RespuestaUsuarioEntity> {}
