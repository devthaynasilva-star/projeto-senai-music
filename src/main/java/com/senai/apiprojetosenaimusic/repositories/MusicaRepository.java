package com.senai.apiprojetosenaimusic.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.senai.apiprojetosenaimusic.entities.Musica;

public interface MusicaRepository extends JpaRepository<Musica, Long> {

}
