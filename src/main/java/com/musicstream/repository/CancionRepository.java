package com.musicstream.repository;


import com.musicstream.entity.Cancion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.musicstream.repository.CancionRepository;

public interface CancionRepository extends JpaRepository<Cancion, Integer> {

    boolean existsByTituloIgnoreCaseAndArtista_IdArtista(String titulo, Integer idArtista);

    List<Cancion> findByArtista_GeneroMusicalIgnoreCase(String genero);
}
