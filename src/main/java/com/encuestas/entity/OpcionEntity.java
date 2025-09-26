package com.encuestas.entity;

import jakarta.persistence.*;

@Entity
public class OpcionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String texto;
}
