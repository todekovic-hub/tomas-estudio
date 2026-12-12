CREATE DATABASE IF NOT EXISTS tomas_estudio;
USE tomas_estudio;

CREATE TABLE IF NOT EXISTS artistas (
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        rut VARCHAR(20) NOT NULL UNIQUE,
    nombre_artistico VARCHAR(120) NOT NULL,
    contacto VARCHAR(120) NOT NULL
    );

CREATE TABLE IF NOT EXISTS proyectos_audio (
                                               id INT AUTO_INCREMENT PRIMARY KEY,
                                               codigo VARCHAR(20) NOT NULL UNIQUE,
    titulo VARCHAR(80) NOT NULL,
    artista_id INT NOT NULL,
    tipo_proyecto VARCHAR(30) NOT NULL,
    estado VARCHAR(30) NOT NULL,
    fecha_entrega DATE,
    horas_estimadas INT NOT NULL,
    tarifa_hora DOUBLE NOT NULL,
    cantidad_pistas INT,
    formato_salida VARCHAR(10),
    sala VARCHAR(30),
    ingeniero_residente BOOLEAN,
    CONSTRAINT fk_proyecto_artista FOREIGN KEY (artista_id) REFERENCES artistas(id)
    );

INSERT IGNORE INTO artistas (rut, nombre_artistico, contacto) VALUES
    ('18.452.910-4', 'Los Bunker Beats', 'contacto@bunkerbeats.cl'),
    ('19.823.441-7', 'Camila Voz', '+56 9 8451 2290');

INSERT IGNORE INTO proyectos_audio (
    codigo, titulo, artista_id, tipo_proyecto, estado, fecha_entrega,
    horas_estimadas, tarifa_hora, cantidad_pistas, formato_salida, sala, ingeniero_residente
) VALUES
    ('PRJ-101', 'Single Verano', 1, 'MEZCLA_MASTER', 'MEZCLANDO', '2026-12-15', 10, 35000, 24, 'WAV', NULL, NULL),
    ('PRJ-102', 'EP Acústico', 2, 'GRABACION_SESION', 'EN_PRODUCCION', '2026-12-18', 6, 40000, NULL, NULL, 'Sala A', TRUE);