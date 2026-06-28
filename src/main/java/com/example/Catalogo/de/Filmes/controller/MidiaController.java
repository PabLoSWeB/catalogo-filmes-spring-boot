package com.example.Catalogo.de.Filmes.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.example.Catalogo.de.Filmes.model.Midia;
import com.example.Catalogo.de.Filmes.service.MidiaService;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/midias")
public class MidiaController {
    
    private MidiaService midiaService;

    public MidiaController (MidiaService midiaService){
        this.midiaService = midiaService;
    }

    @PostMapping("/criado")
    public Midia criarNovo(@RequestBody Midia midia) {
        //TODO: process POST request
        return midiaService.salvarMidias(midia);
    }

    @GetMapping("/lista")
    public List<Midia> listarMidias() {
        return midiaService.listaMidias();
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Midia midia = midiaService.buscarPorId(id);
        return ResponseEntity.ok(midia);
        
    }
    
    @GetMapping("/medias")
    public double mediaNotas() {
        return midiaService.calcularMediaNotas();
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletarMidia (@PathVariable Long id){
            midiaService.deletarPorId(id);
            return ResponseEntity.ok("Midia deletada!");
    }
    
}
