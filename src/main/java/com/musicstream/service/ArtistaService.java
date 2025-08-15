package com.musicstream.service;

import com.musicstream.entity.Artista;
import com.musicstream.repository.ArtistaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistaService {

    private final ArtistaRepository repo;

    public ArtistaService(ArtistaRepository repo) {
        this.repo = repo;
    }

    public List<Artista> listar() {
        return repo.findAll();
    }

    public Optional<Artista> obtener(Integer id) {
        return repo.findById(id);
    }

    public Artista crear(Artista artista) {
        if (repo.existsByNombreArtistaIgnoreCase(artista.getNombreArtista())) {
            throw new RuntimeException("Ya existe un artista con ese nombre");
        }
        return repo.save(artista);
    }

    public Artista actualizar(Integer id, Artista artista) {
        return repo.findById(id).map(a -> {
            a.setNombreArtista(artista.getNombreArtista());
            a.setPaisOrigen(artista.getPaisOrigen());
            a.setGeneroMusical(artista.getGeneroMusical());
            a.setFechaDebut(artista.getFechaDebut());
            return repo.save(a);
        }).orElseThrow(() -> new RuntimeException("Artista no encontrado"));
    }

    public void eliminar(Integer id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Artista no encontrado");
        }
        repo.deleteById(id);
    }
}
