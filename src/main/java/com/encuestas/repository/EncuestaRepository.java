package com.encuestas.repository;

import com.encuestas.entity.EncuestaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EncuestaRepository implements PanacheRepository<EncuestaEntity> {}
