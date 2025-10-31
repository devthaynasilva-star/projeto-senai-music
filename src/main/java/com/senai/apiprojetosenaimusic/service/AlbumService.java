package com.senai.apiprojetosenaimusic.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.senai.apiprojetosenaimusic.entities.Album;
import com.senai.apiprojetosenaimusic.repositories.AlbumRepository;

@Service
public class AlbumService {

    private final AlbumRepository repository;

    public AlbumService(AlbumRepository repository) {
        this.repository = repository;
    }

    public Album salvar(Album album) {
        return repository.save(album);
    }

    public List<Album> listar() {
        return repository.findAll();
    }

    
    public Album atualizar(Long id, Album albumNovo) {
        Album albumVelho = repository.findById(id).get();
        albumVelho.setTitulo(albumVelho.getTitulo());
        albumVelho.setGenero(albumVelho.getGenero());
        albumVelho.setQtdMusicas(albumVelho.getQtdMusicas());
        albumVelho.setAnoLancamento(albumVelho.getAnoLancamento());
        return repository.save(albumVelho);
    }
    

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}