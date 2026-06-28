package com.example.Catalogo.de.Filmes.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.Catalogo.de.Filmes.exception.RecursoNaoEncontradoException;
import com.example.Catalogo.de.Filmes.model.Midia;
import com.example.Catalogo.de.Filmes.repository.MidiaRepository;

import jakarta.persistence.Id;


@Service
public class MidiaService {
    
    private MidiaRepository midiaRepository;

    public MidiaService (MidiaRepository midiaRepository){
        this.midiaRepository = midiaRepository;
    }

    public Midia salvarMidias (Midia midia) {
        return midiaRepository.save(midia);
    }

    public List<Midia> listaMidias (){
        return midiaRepository.findAll();
    }

    public Midia buscarPorId (Long id){
        return midiaRepository.findById(id).orElseThrow(()->
        new RecursoNaoEncontradoException("Produto com ID "+ id +" nao encontrado/registrado!"));
    }

    public void deletarPorId(Long id){

        if (!midiaRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Produto com " + id + " nao encontrado/resgistrado!");
        }
        midiaRepository.deleteById(id);
    }

    double soma = 0;
    int i = 0;
    double media = 0;

    public double calcularMediaNotas(){
        List<Midia> midia = listaMidias();
        for (i = 0; midia.size() > i; i++){
            soma = midia.get(i).getNota() + soma;

    }
    return soma / midia.size();
    }


}
