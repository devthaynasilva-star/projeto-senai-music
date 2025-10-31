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

import com.senai.apiprojetosenaimusic.entities.Album;
import com.senai.apiprojetosenaimusic.service.AlbumService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/albuns")
public class AlbumController {

    private final AlbumService service;

    public AlbumController(AlbumService service) {
        this.service = service;
    }

    @PostMapping
    public Album salvar(@Valid @RequestBody Album album) {
        return service.salvar(album);
    }

    @GetMapping
    public List<Album> listar() {
        return service.listar();
    }

    @PutMapping("/{id}")
    public Album atualizar(@PathVariable Long id, @Valid @RequestBody Album album) {
        return service.atualizar(id, album);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}