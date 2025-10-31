package com.senai.apiprojetosenaimusic.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.senai.apiprojetosenaimusic.entities.Artista;
import com.senai.apiprojetosenaimusic.repositories.ArtistaRepository;

@Service
public class ArtistaService {

    private final ArtistaRepository repository;

    public ArtistaService(ArtistaRepository repository) {
        this.repository = repository;
    }

    public Artista salvar(Artista artista) {
        return repository.save(artista);
    }

    public List<Artista> listar() {
        return repository.findAll();
    }

    public Artista atualizar(Long id, Artista artista) {
        Artista artistaExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artista não encontrado"));

        artistaExistente.setNome(artista.getNome());
        artistaExistente.setGeneroMusical(artista.getGeneroMusical());
        artistaExistente.setNacionalidade(artista.getNacionalidade());
        artistaExistente.setAnoEstreia(artista.getAnoEstreia());

        return repository.save(artistaExistente);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}