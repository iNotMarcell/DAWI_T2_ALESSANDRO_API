package com.musicstream.report;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReporteService service;

    public ReporteController(ReporteService service) {
        this.service = service;
    }

    // Endpoint para obtener canciones por género
    @GetMapping("/canciones-genero/{genero}")
    public Map<String, Object> cancionesPorGenero(@PathVariable String genero) {
        return service.cancionesPorGenero(genero);
    }
}
