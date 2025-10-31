package com.senai.apiprojetosenaimusic.repositories;


import org.springframework.data.jpa.repository.JpaRepository;

import com.senai.apiprojetosenaimusic.entities.Album;

public interface AlbumRepository extends JpaRepository<Album, Long> {

}
