package com.musicstream.controller;

import com.musicstream.entity.Artista;
import com.musicstream.service.ArtistaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artistas")
public class ArtistaController {

    private final ArtistaService service;

    public ArtistaController(ArtistaService service) {
        this.service = service;
    }
    @GetMapping
    public List<Artista> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artista> obtener(@PathVariable Integer id) {
        return service.obtener(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Artista> crear(@RequestBody Artista artista) {
        return ResponseEntity.ok(service.crear(artista));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Artista> actualizar(@PathVariable Integer id, @RequestBody Artista artista) {
        return ResponseEntity.ok(service.actualizar(id, artista));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
