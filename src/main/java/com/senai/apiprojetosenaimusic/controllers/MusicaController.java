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

import com.senai.apiprojetosenaimusic.entities.Musica;
import com.senai.apiprojetosenaimusic.service.MusicaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/musicas")
public class MusicaController {

    private final MusicaService service;

    public MusicaController(MusicaService service) {
        this.service = service;
    }

    @PostMapping
    public Musica salvar(@Valid @RequestBody Musica musica) {
        return service.salvar(musica);
    }

    @GetMapping
    public List<Musica> listar() {
        return service.listar();
    }

    @PutMapping("/{id}")
    public Musica atualizar(@PathVariable Long id, @Valid @RequestBody Musica musica) {
        return service.atualizar(id, musica);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}