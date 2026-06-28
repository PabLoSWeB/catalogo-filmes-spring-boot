package com.example.Catalogo.de.Filmes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Midia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private Integer anoLancamento;

    @Enumerated(EnumType.STRING)
    private TipoMidia midia;

    @Enumerated(EnumType.STRING)
    private Status status;
    
    private double nota;

    @Enumerated (EnumType.STRING)
    private Genero genero;
}
