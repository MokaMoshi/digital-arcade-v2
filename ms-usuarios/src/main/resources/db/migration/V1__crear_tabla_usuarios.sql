CREATE TABLE IF NOT EXISTS rol (
    id_rol INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(30) NOT NULL,
    descripcion VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS usuario ( 
    id_usuario INT AUTO_INCREMENT PRIMARY KEY, 
    nombre VARCHAR(50) NOT NULL, 
    correo VARCHAR(100) NOT NULL, 
    contrasena VARCHAR(8) NOT NULL, 
    nombre_usuario VARCHAR(20) NOT NULL, 
    estado VARCHAR(20) NOT NULL, 
    id_rol_fk INT, 
    CONSTRAINT fk_usuario_rol FOREIGN KEY (id_rol_fk) REFERENCES rol(id_rol) ON DELETE SET NULL 
);

INSERT INTO rol (nombre, descripcion) VALUES ('Administrador', 'Gestiona el sistema y administra usuarios.');
INSERT INTO rol (nombre, descripcion) VALUES ('Vendedor', 'Publica y administra los ítems en venta.');
INSERT INTO rol (nombre, descripcion) VALUES ('Comprador', 'Compra ítems publicados por otros usuarios.');

INSERT INTO usuario (nombre, correo, contrasena, nombre_usuario, estado, id_rol_fk) VALUES ('Lucas Romero', 'lucas.romero@email.com', 'lucas123', 'LucasR', 'Activo', 2);
INSERT INTO usuario (nombre, correo, contrasena, nombre_usuario, estado, id_rol_fk) VALUES ('Valentina Ríos', 'valentina.rios@email.com', 'vale2026', 'ValeR', 'Activo', 3);
INSERT INTO usuario (nombre, correo, contrasena, nombre_usuario, estado, id_rol_fk) VALUES ('Mateo Salinas', 'mateo.salinas@email.com', 'mateo321', 'MateoS', 'Activo', 3);
INSERT INTO usuario (nombre, correo, contrasena, nombre_usuario, estado, id_rol_fk) VALUES ('Camila Fuentes', 'camila.fuentes@email.com', 'cami2026', 'CamilaF', 'Suspendido', 2);
INSERT INTO usuario (nombre, correo, contrasena, nombre_usuario, estado, id_rol_fk) VALUES ('Ignacio Herrera', 'ignacio.herrera@email.com', 'admin001', 'IgnacioH', 'Activo', 1);