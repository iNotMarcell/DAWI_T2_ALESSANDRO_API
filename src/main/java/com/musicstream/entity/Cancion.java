package com.musicstream.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "cancion", uniqueConstraints = {
        @UniqueConstraint(name = "uk_titulo_artista", columnNames = {"titulo", "id_artista"})
})
public class Cancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cancion")
    private Integer idCancion;

    @Column(name = "titulo", length = 150, nullable = false)
    private String titulo;

    @Column(name = "duracion_segundos", nullable = false)
    private int duracionSegundos;

    @Column(name = "fecha_lanzamiento", nullable = false)
    private LocalDate fechaLanzamiento;

    @Column(name = "numero_reproducciones")
    private int numeroReproducciones = 0;

    @ManyToOne
    @JoinColumn(name = "id_artista", nullable = false)
    private Artista artista;

    public Integer getIdCancion() {
        return idCancion;
    }
    public void setIdCancion(Integer idCancion) {
        this.idCancion = idCancion;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public int getDuracionSegundos() {
        return duracionSegundos;
    }
    public void setDuracionSegundos(int duracionSegundos) {
        this.duracionSegundos = duracionSegundos;
    }
    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }
    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }
    public int getNumeroReproducciones() {
        return numeroReproducciones;
    }
    public void setNumeroReproducciones(int numeroReproducciones) {
        this.numeroReproducciones = numeroReproducciones;
    }
    public Artista getArtista() {
        return artista;
    }
    public void setArtista(Artista artista) {
        this.artista = artista;
    }
}
