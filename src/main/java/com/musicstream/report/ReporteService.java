package com.musicstream.report;

import com.musicstream.entity.Cancion;
import com.musicstream.repository.CancionRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReporteService {

    private final CancionRepository cancionRepo;

    public ReporteService(CancionRepository cancionRepo) {
        this.cancionRepo = cancionRepo;
    }

    // Reporte: canciones por género musical del artista
    public Map<String, Object> cancionesPorGenero(String genero) {
        Map<String, Object> respuesta = new HashMap<>();
        List<Cancion> canciones = cancionRepo.findByArtista_GeneroMusicalIgnoreCase(genero);

        respuesta.put("total", canciones.size());
        respuesta.put("canciones", canciones);

        return respuesta;
    }
}
