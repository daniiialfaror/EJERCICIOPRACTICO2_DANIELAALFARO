CREATE DATABASE IF NOT EXISTS cine
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE cine;

-- Roles
INSERT INTO rol (id, nombre)
VALUES
(1, 'ADMIN'),
(2, 'USUARIO')
ON DUPLICATE KEY UPDATE nombre = VALUES(nombre);

-- Usuario administrador de prueba
-- La contraseña debe estar guardada con BCrypt.
-- Crea el administrador desde la aplicación si aún no existe.