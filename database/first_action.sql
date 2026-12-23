DROP DATABASE IF EXISTS first_action;
CREATE DATABASE first_action;
USE first_action;

CREATE TABLE usuario (
  id INT UNSIGNED AUTO_INCREMENT,
  nombre VARCHAR(120) NOT NULL,
  correo VARCHAR(120) NOT NULL,
  pais CHAR(2) NOT NULL,                -- código ISO: ES, FR...
  rol ENUM('ADMIN','USER') NOT NULL DEFAULT 'USER',
  password_hash VARCHAR(60) NOT NULL,   -- bcrypt genera 60 caracteres
  CONSTRAINT pk_usuario PRIMARY KEY (id),
  CONSTRAINT uq_usuario_correo UNIQUE (correo)
);

CREATE TABLE color (
  id INT UNSIGNED AUTO_INCREMENT,
  nombre VARCHAR(30) NOT NULL,
  hex CHAR(7) NULL,                     -- MULTICOLOR no tiene
  neutro BOOLEAN NOT NULL DEFAULT FALSE,
  CONSTRAINT pk_color PRIMARY KEY (id),
  CONSTRAINT uq_color_nombre UNIQUE (nombre)
);

CREATE TABLE rango_temperatura (
  id INT UNSIGNED AUTO_INCREMENT,
  nombre VARCHAR(30) NOT NULL,
  temp_min INT NOT NULL,                -- incluida
  temp_max INT NOT NULL,                -- no incluida
  CONSTRAINT pk_rango_temperatura PRIMARY KEY (id),
  CONSTRAINT uq_rango_nombre UNIQUE (nombre),
  CONSTRAINT chk_rango CHECK (temp_min < temp_max)
);

CREATE TABLE prenda (
  id INT UNSIGNED AUTO_INCREMENT,
  usuario_id INT UNSIGNED NOT NULL,
  nombre VARCHAR(120) NOT NULL,
  foto_url VARCHAR(500),
  parte ENUM('ARRIBA','ABAJO','CALZADO','ABRIGO') NOT NULL,
  color_id INT UNSIGNED NOT NULL,
  impermeable BOOLEAN NOT NULL DEFAULT FALSE,
  marca VARCHAR(100),
  material VARCHAR(100),
  CONSTRAINT pk_prenda PRIMARY KEY (id),
  CONSTRAINT uq_prenda_usuario_nombre UNIQUE (usuario_id, nombre),
  CONSTRAINT fk_prenda_usuario FOREIGN KEY (usuario_id)
    REFERENCES usuario(id) ON DELETE CASCADE,
  CONSTRAINT fk_prenda_color FOREIGN KEY (color_id)
    REFERENCES color(id)

);

CREATE TABLE prenda_rango (
    prenda_id INT UNSIGNED NOT NULL,
    rango_temperatura_id INT UNSIGNED NOT NULL,
    PRIMARY KEY (prenda_id, rango_temperatura_id),
    FOREIGN KEY (prenda_id) REFERENCES prenda(id) ON DELETE CASCADE,
    FOREIGN KEY (rango_temperatura_id) REFERENCES rango_temperatura(id)
);

CREATE TABLE prenda_uso (
  prenda_id INT UNSIGNED NOT NULL,
  uso ENUM('CASUAL','TRABAJO','DEPORTE','FIESTA','ARREGLADO','CASA') NOT NULL,
  CONSTRAINT pk_prenda_uso PRIMARY KEY (prenda_id, uso),
  CONSTRAINT fk_prenda_uso_prenda FOREIGN KEY (prenda_id)
    REFERENCES prenda(id) ON DELETE CASCADE
);

CREATE TABLE conjunto (
  id INT UNSIGNED AUTO_INCREMENT,
  usuario_id INT UNSIGNED NOT NULL,
  nombre VARCHAR(120) NOT NULL,
  fecha_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT pk_conjunto PRIMARY KEY (id),
  CONSTRAINT uq_conjunto_usuario_nombre UNIQUE (usuario_id, nombre),
  CONSTRAINT fk_conjunto_usuario FOREIGN KEY (usuario_id)
    REFERENCES usuario(id) ON DELETE CASCADE
);

CREATE TABLE conjunto_prenda (
  conjunto_id INT UNSIGNED NOT NULL,
  prenda_id INT UNSIGNED NOT NULL,
  CONSTRAINT pk_conjunto_prenda PRIMARY KEY (conjunto_id, prenda_id),
  CONSTRAINT fk_cp_conjunto FOREIGN KEY (conjunto_id)
    REFERENCES conjunto(id) ON DELETE CASCADE,
  CONSTRAINT fk_cp_prenda FOREIGN KEY (prenda_id)
    REFERENCES prenda(id) ON DELETE CASCADE
);

INSERT INTO color (nombre, hex, neutro) VALUES
('NEGRO','#000000',TRUE), ('BLANCO','#FFFFFF',TRUE), ('GRIS','#808080',TRUE),
('ROJO','#D32F2F',FALSE), ('NARANJA','#F57C00',FALSE), ('AMARILLO','#FBC02D',FALSE),
('VERDE','#388E3C',FALSE), ('AZUL','#1976D2',FALSE), ('MORADO','#7B1FA2',FALSE),
('ROSA','#EC407A',FALSE), ('MARRON','#795548',FALSE), ('BEIGE','#D7C4A3',TRUE),
('MULTICOLOR',NULL,FALSE);

INSERT INTO rango_temperatura (nombre, temp_min, temp_max) VALUES
('FRIO',-30,12), ('FRESCO',12,18), ('TEMPLADO',18,25), ('CALOR',25,50);



INSERT INTO usuario (id, nombre, correo, pais, rol, password_hash) VALUES
(1, 'Admin Prueba', 'admin@example.com', 'ES', 'ADMIN', 'hash_de_prueba'),
(2, 'Ana Prueba',   'ana@example.com',   'ES', 'USER',  'hash_de_prueba');

-- color_id: 1 NEGRO, 2 BLANCO, 8 AZUL, 12 BEIGE
INSERT INTO prenda (id, usuario_id, nombre, parte, color_id, impermeable) VALUES
(1, 2, 'Camiseta blanca',   'ARRIBA',  2,  FALSE),
(2, 2, 'Sudadera beige',    'ARRIBA',  12, FALSE),
(3, 2, 'Vaqueros azules',   'ABAJO',   8,  FALSE),
(4, 2, 'Pantalon corto',    'ABAJO',   1,  FALSE),
(5, 2, 'Zapatillas blancas','CALZADO', 2,  FALSE),
(6, 2, 'Botas negras',      'CALZADO', 1,  TRUE),
(7, 2, 'Chubasquero azul',  'ABRIGO',  8,  TRUE);

-- rango: 1 FRIO, 2 FRESCO, 3 TEMPLADO, 4 CALOR
INSERT INTO prenda_rango (prenda_id, rango_temperatura_id) VALUES
(1,3),
(1,4),
(2,1),
(2,2),
(3,1),
(3,2),
(3,3),
(4,4),
(5,2),
(5,3),
(5,4),
(6,1),
(6,2),
(7,1),
(7,2);

INSERT INTO prenda_uso (prenda_id, uso) VALUES
(1,'CASUAL'), (1,'DEPORTE'),
(2,'CASUAL'), (2,'CASA'),
(3,'CASUAL'), (3,'TRABAJO'),
(4,'CASUAL'), (4,'DEPORTE'),
(5,'CASUAL'), (5,'DEPORTE'),
(6,'CASUAL'), (6,'TRABAJO'),
(7,'CASUAL'), (7,'TRABAJO');

INSERT INTO conjunto (id, usuario_id, nombre) VALUES
(1, 2, 'Dia fresco'),
(2, 2, 'Dia de calor');

INSERT INTO conjunto_prenda (conjunto_id, prenda_id) VALUES
(1,2), (1,3), (1,6), (1,7),
(2,1), (2,4), (2,5);
