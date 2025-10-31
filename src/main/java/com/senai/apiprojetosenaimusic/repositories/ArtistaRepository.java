package com.senai.apiprojetosenaimusic.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.senai.apiprojetosenaimusic.entities.Artista;

public interface ArtistaRepository extends JpaRepository<Artista, Long> {

}
