--Creamos la base de datos
DROP DATABASE IF EXISTS FirstAction;
CREATE  DATABASE FirstAction;

-- Enum para el rol del usuario
DROP TYPE IF EXISTS tipo_rol;
CREATE TYPE tipo_rol AS ENUM(
    'usuario',
    'administrador'
);


--Tabla usuario
DROP TABLE IF EXISTS usuario;
CREATE TABLE usuario(
    id_usuario SERIAL,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(255) NOT NULL,
    ciudad VARCHAR(100) NOT NULL,
    rol tipo_rol NOT NULL,
    CONSTRAINT pk_usuario PRIMARY KEY(id_usuario),
    CONSTRAINT uq_usuario_correo UNIQUE(correo)
);

--Tabla recomendacion
DROP TABLE IF EXISTS recomendacion;
CREATE TABLE recomendacion(
    id_recomendacion SERIAL ,
    condicion VARCHAR(100)  NOT NULL,
    umbral DECIMAL(5,2) NOT NULL,
    categoria_afectada VARCHAR,
    CONSTRAINT pk_recomendacion PRIMARY KEY(id_recomendacion)

);

--- Enum para la estación de la prenda
DROP TYPE IF EXISTS tipo_estacion;
CREATE TYPE tipo_estacion AS ENUM(
    'primavera',
    'verano',
    'otono',
    'invierno'
);

-- Tabla prenda 
DROP TABLE IF EXISTS prenda;
CREATE TABLE prenda(
    id_prenda SERIAL,
    id_usuario INT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    color VARCHAR(100) NOT NULL,
    material VARCHAR(100) NOT NULL,
    estacion tipo_estacion NOT NULL,
    CONSTRAINT pk_prenda PRIMARY KEY(id_prenda),
    CONSTRAINT fk_prenda_usuario
    FOREIGN KEY(id_usuario)
    REFERENCES usuario(id_usuario)
    ON DELETE CASCADE
    ON UPDATE CASCADE
);

--Tabla Conjunto 
DROP TABLE IF EXISTS conjunto;
CREATE TABLE conjunto(
    id_conjunto SERIAL,
    id_usuario INT NOT NULL,
    favorito BOOLEAN,
    actividad VARCHAR(100),
    humedad DECIMAL(5,2) NOT NULL,
    isLluvia BOOLEAN NOT NULL,
    temperatura DECIMAL(5,2) NOT NULL,
    fecha DATE NOT NULL,
    CONSTRAINT pk_conjunto PRIMARY KEY(id_conjunto),
    CONSTRAINT fk_conjunto_usuario
        FOREIGN KEY(id_usuario)
        REFERENCES usuario(id_usuario)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);


-- Tabla conjunto_prenda
DROP TABLE IF EXISTS conjunto_prenda;
CREATE TABLE conjunto_prenda(
    id_conjunto INT,
    id_prenda IN NOT NULL,
    CONSTRAINT pk_conjunto_prenda PRIMARY KEY(id_conjunto,id_prenda),
    CONSTRAINT fk_cp_prenda FOREIGN KEY (id_prenda)
    REFERENCES prenda (id_prenda)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
    CONSTRAINT fk_cp_conjunto FOREIGN KEY(id_conjunto)
    REFERENCES conjunto (id_conjunto)
    ON DELETE CASCADE
    ON UPDATE CASCADE

);



