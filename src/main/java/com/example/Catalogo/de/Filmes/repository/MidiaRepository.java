package com.example.Catalogo.de.Filmes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Catalogo.de.Filmes.model.Midia;



@Repository
public interface MidiaRepository extends JpaRepository<Midia, Long>{
    
}
