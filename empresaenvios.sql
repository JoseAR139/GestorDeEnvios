-- Script Empresa de Envíos (ejecutar en XAMPP > phpMyAdmin > pestaña SQL)
-- Borra y vuelve a crear las tablas, con 3 envíos de ejemplo.
CREATE DATABASE IF NOT EXISTS empresaenvios CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE empresaenvios;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS envios;
DROP TABLE IF EXISTS clientes;
SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE clientes (
  id INT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(80) NOT NULL,
  telefono VARCHAR(9) NOT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE envios (
  codigo VARCHAR(10) NOT NULL,
  cliente_id INT NOT NULL,
  tipo VARCHAR(30) NOT NULL,
  costo_base INT NOT NULL,
  estado VARCHAR(20) NOT NULL DEFAULT 'Recibido',
  PRIMARY KEY (codigo),
  CONSTRAINT fk_envios_cliente FOREIGN KEY (cliente_id)
    REFERENCES clientes (id) ON DELETE CASCADE ON UPDATE CASCADE
);

INSERT INTO clientes (nombre, telefono) VALUES
('Comercial Andes', '912345678'),
('Tienda Los Aromos', '987654321');

INSERT INTO envios (codigo, cliente_id, tipo, costo_base, estado) VALUES
('ENV-0001', 1, 'Documento', 3000, 'Recibido'),
('ENV-0002', 1, 'Paquete', 6500, 'Recibido'),
('ENV-0003', 2, 'Paquete', 15000, 'En ruta');
