package com.musicstream.repository;

import com.musicstream.entity.Artista;
import com.musicstream.entity.Cancion;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReporteRepository extends JpaRepository<Cancion, Integer> {

    @Query("""
           SELECT a FROM Artista a
           LEFT JOIN a.canciones c
           GROUP BY a
           ORDER BY COUNT(c) DESC
           """)
    List<Artista> artistaConMasCanciones(Pageable pageable);

    @Query("""
           SELECT a.generoMusical, AVG(c.duracionSegundos)
           FROM Cancion c JOIN c.artista a
           GROUP BY a.generoMusical
           """)
    List<Object[]> promedioDuracionPorGenero();

    @Query("""
           SELECT a.paisOrigen, COALESCE(SUM(c.numeroReproducciones),0)
           FROM Artista a LEFT JOIN a.canciones c
           GROUP BY a.paisOrigen
           """)
    List<Object[]> totalReproduccionesPorPais();

    @Query("""
           SELECT a, COALESCE(SUM(c.numeroReproducciones),0) AS total
           FROM Artista a LEFT JOIN a.canciones c
           GROUP BY a
           ORDER BY total DESC
           """)
    List<Object[]> topArtistas(Pageable pageable);
}
