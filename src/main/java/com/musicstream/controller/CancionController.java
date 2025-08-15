package com.musicstream.controller;

import com.musicstream.entity.Cancion;
import com.musicstream.service.CancionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/canciones")
public class CancionController {

    private final CancionService service;

    public CancionController(CancionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cancion> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cancion> obtener(@PathVariable Integer id) {
        return ResponseEntity.ok(service.obtener(id));
    }

    @PostMapping
    public ResponseEntity<Cancion> crear(@RequestBody Cancion cancion) {
        return ResponseEntity.ok(service.crear(cancion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

