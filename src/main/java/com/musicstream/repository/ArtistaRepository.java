package com.musicstream.repository;

import com.musicstream.entity.Artista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtistaRepository extends JpaRepository<Artista, Integer> {
    boolean existsByNombreArtistaIgnoreCase(String nombreArtista);
}
