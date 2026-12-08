-- crea la base de datos del estudio si no existe
CREATE DATABASE IF NOT EXISTS tomas_estudio;
USE tomas_estudio;

-- tabla de artistas relacionados con los proyectos
CREATE TABLE IF NOT EXISTS artistas (
                                        id INT AUTO_INCREMENT PRIMARY KEY, -- id unico del artista
                                        nombre_artistico VARCHAR(120) NOT NULL, -- nombre que aparece en el estudio
    estilo_musical VARCHAR(80) -- genero o estilo principal
    );

-- tabla de proyectos de audio (mezcla/master y grabacion de sesion)
CREATE TABLE IF NOT EXISTS proyectos_audio (
                                               id INT AUTO_INCREMENT PRIMARY KEY, -- id unico del proyecto
                                               titulo VARCHAR(150) NOT NULL, -- nombre del proyecto
    artista_id INT NOT NULL, -- fk hacia artistas
    tipo_proyecto VARCHAR(30) NOT NULL, -- MEZCLA_MASTER o GRABACION_SESION
    estado VARCHAR(30) NOT NULL, -- PENDIENTE, EN_PROCESO o TERMINADO
    fecha_entrega DATE, -- fecha limite acordada
    precio_base DOUBLE NOT NULL, -- tarifa base antes de extras
    cantidad_pistas INT, -- solo aplica a mezcla/master
    formato_salida VARCHAR(40), -- formato de entrega (ej: WAV 24-bit)
    horas_estudio INT, -- solo aplica a grabacion en sala
    sala_asignada VARCHAR(60), -- sala reservada (ej: Sala A)
    CONSTRAINT fk_proyecto_artista FOREIGN KEY (artista_id) REFERENCES artistas(id) -- vincula proyecto con artista
    );

-- datos iniciales de prueba para probar el crud en el laboratorio duoc, ya que mi pc no es compatible con mysql :c
INSERT INTO artistas (nombre_artistico, estilo_musical) VALUES
                                                            ('Los Bunker Beats', 'Hip Hop / Boom Bap'),
                                                            ('Camila Voz', 'Pop Alternativo');

INSERT INTO proyectos_audio (
    titulo, artista_id, tipo_proyecto, estado, fecha_entrega, precio_base,
    cantidad_pistas, formato_salida, horas_estudio, sala_asignada
) VALUES
      ('Single Verano', 1, 'MEZCLA_MASTER', 'EN_PROCESO', '2026-12-15', 45000, 24, 'WAV 24-bit', NULL, NULL),
      ('EP Acustico', 2, 'GRABACION_SESION', 'PENDIENTE', '2026-12-18', 30000, NULL, NULL, 4, 'Sala A');