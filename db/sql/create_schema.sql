-- =========================================
-- Base de datos: Cinema MVP
-- =========================================

CREATE DATABASE IF NOT EXISTS cinema_mvp;
USE cinema_mvp;

-- =========================================
-- Tabla de usuarios (antes clientes)
-- =========================================
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    telefono VARCHAR(20),
    password VARCHAR(255) NOT NULL, -- Guardar hash de la contraseña
    estado ENUM('activo', 'inhabilitado') DEFAULT 'activo',
    tipo ENUM('cliente', 'admin') NOT NULL DEFAULT 'cliente',
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- =========================================
-- Tabla de películas
-- =========================================
CREATE TABLE peliculas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    descripcion TEXT,
    imagen_url VARCHAR(500), -- Ruta o URL en almacenamiento
    fecha_estreno DATE,
    duracion INT, -- Duración en minutos
    genero VARCHAR(100), -- Ejemplo: Acción, Comedia, Drama
    precio decimal(10,2) NOT NULL DEFAULT 15.00, -- Precio por entrada
    estado ENUM('activa', 'inhabilitada') DEFAULT 'activa',
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- =========================================
-- Tabla de compras (actualizado para referenciar usuarios)
-- =========================================
CREATE TABLE compras (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    fecha_compra TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total DECIMAL(10,2) NOT NULL,
    metodo_pago ENUM('tarjeta', 'efectivo', 'transferencia') NOT NULL,
    CONSTRAINT fk_compras_usuario FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
        ON DELETE CASCADE
) ENGINE=InnoDB;

-- =========================================
-- Tabla de entradas (tickets)
-- =========================================
CREATE TABLE entradas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_compra INT NOT NULL,
    id_pelicula INT NOT NULL,
    silla VARCHAR(5),
    precio_unitario DECIMAL(10,2) NOT NULL,
    CONSTRAINT fk_entradas_compra FOREIGN KEY (id_compra) REFERENCES compras(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_entradas_pelicula FOREIGN KEY (id_pelicula) REFERENCES peliculas(id)
        ON DELETE CASCADE
) ENGINE=InnoDB;

-- =========================================
-- Vista para consultar compras de usuarios
-- =========================================
CREATE OR REPLACE VIEW vista_compras_usuarios AS
SELECT
    u.id AS usuario_id,
    u.nombre,
    u.apellido,
    p.titulo AS pelicula,
    e.silla,
    e.precio_unitario,
    co.total,
    co.fecha_compra
FROM usuarios u
JOIN compras co ON u.id = co.id_usuario
JOIN entradas e ON co.id = e.id_compra
JOIN peliculas p ON e.id_pelicula = p.id;
