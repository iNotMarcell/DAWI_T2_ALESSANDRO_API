CREATE DATABASE IF NOT EXISTS musicstream_db;
USE musicstream_db;

CREATE TABLE artista (
    id_artista INT PRIMARY KEY AUTO_INCREMENT,
    nombre_artista VARCHAR(100) NOT NULL,
    pais_origen VARCHAR(50) NOT NULL,
    genero_musical VARCHAR(50) NOT NULL,
    fecha_debut DATE NOT NULL
);

CREATE TABLE cancion (
    id_cancion INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(150) NOT NULL,
    duracion_segundos INT NOT NULL,
    fecha_lanzamiento DATE NOT NULL,
    numero_reproducciones INT DEFAULT 0,
    id_artista INT,
    FOREIGN KEY (id_artista) REFERENCES artista(id_artista)
);
