package com.musicstream.service;

import com.musicstream.entity.Artista;
import com.musicstream.entity.Cancion;
import com.musicstream.repository.ArtistaRepository;
import com.musicstream.repository.CancionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CancionService {

    private final CancionRepository cancionRepo;
    private final ArtistaRepository artistaRepo;

    public CancionService(CancionRepository cancionRepo, ArtistaRepository artistaRepo) {
        this.cancionRepo = cancionRepo;
        this.artistaRepo = artistaRepo;
    }

    public List<Cancion> listar() {
        return cancionRepo.findAll();
    }

    public Cancion obtener(Integer id) {
        return cancionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Canción no encontrada"));
    }

    public Cancion crear(Cancion cancion) {

        Artista artista = artistaRepo.findById(cancion.getArtista().getIdArtista())
                .orElseThrow(() -> new RuntimeException("Artista no encontrado"));

        if (cancionRepo.existsByTituloIgnoreCaseAndArtista_IdArtista(cancion.getTitulo(), artista.getIdArtista())) {
            throw new RuntimeException("Ya existe una canción con ese título para este artista");
        }

        cancion.setArtista(artista);
        return cancionRepo.save(cancion);
    }

    public void eliminar(Integer id) {
        if (!cancionRepo.existsById(id)) {
            throw new RuntimeException("Canción no encontrada");
        }
        cancionRepo.deleteById(id);
    }
}
