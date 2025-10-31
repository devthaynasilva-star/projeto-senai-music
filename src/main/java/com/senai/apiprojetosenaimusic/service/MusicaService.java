package com.senai.apiprojetosenaimusic.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.senai.apiprojetosenaimusic.entities.Musica;
import com.senai.apiprojetosenaimusic.repositories.MusicaRepository;

@Service
public class MusicaService {

    private final MusicaRepository repository;

    public MusicaService(MusicaRepository repository) {
        this.repository = repository;
    }

    public Musica salvar(Musica musica) {
        return repository.save(musica);
    }

    public List<Musica> listar() {
        return repository.findAll();
    }

    public Musica atualizar(Long id, Musica musica) {
        Musica existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Música não encontrada"));

        existente.setTitulo(musica.getTitulo());
        existente.setGenero(musica.getGenero());
        existente.setDuracao(musica.getDuracao());
        existente.setAnoLancamento(musica.getAnoLancamento());

        return repository.save(existente);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}