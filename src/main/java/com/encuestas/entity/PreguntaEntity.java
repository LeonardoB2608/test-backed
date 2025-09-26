package com.encuestas.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class PreguntaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String texto;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    public List<OpcionEntity> opciones;
}
