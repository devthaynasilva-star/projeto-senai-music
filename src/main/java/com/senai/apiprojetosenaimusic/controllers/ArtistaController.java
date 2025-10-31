package com.senai.apiprojetosenaimusic.controllers;


import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.apiprojetosenaimusic.entities.Artista;
import com.senai.apiprojetosenaimusic.service.ArtistaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/artistas")
public class ArtistaController {

    private final ArtistaService service;

    public ArtistaController(ArtistaService service) {
        this.service = service;
    }

    @PostMapping
    public Artista salvar(@Valid @RequestBody Artista artista) {
        return service.salvar(artista);
    }

    @GetMapping
    public List<Artista> listar() {
        return service.listar();
    }

    @PutMapping("/{id}")
    public Artista atualizar(@PathVariable Long id, @Valid @RequestBody Artista artista) {
        return service.atualizar(id, artista);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}