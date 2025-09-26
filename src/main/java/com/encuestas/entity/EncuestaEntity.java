package com.encuestas.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class EncuestaEntity extends PanacheEntity {
    public String titulo;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    public List<PreguntaEntity> preguntas;
}
