CREATE TABLE IF NOT EXISTS metodo_pago (
    id_metodo_pago INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    descripcion VARCHAR(200) NOT NULL
);

CREATE TABLE IF NOT EXISTS transaccion (
    id_transaccion INT AUTO_INCREMENT PRIMARY KEY,
    fecha VARCHAR(10) NOT NULL,
    hora VARCHAR(8) NOT NULL,
    monto_total INT NOT NULL,
    estado VARCHAR(20) NOT NULL,
    id_usuario INT,
    id_item INT,
    id_metodo_pago_fk INT,
    CONSTRAINT fk_transaccion_metodo_pago FOREIGN KEY (id_metodo_pago_fk) REFERENCES metodo_pago(id_metodo_pago) ON DELETE SET NULL
);

INSERT INTO metodo_pago (nombre, descripcion) VALUES ('Tarjeta de Débito', 'Pago realizado mediante tarjeta de débito.');
INSERT INTO metodo_pago (nombre, descripcion) VALUES ('Tarjeta de Crédito', 'Pago realizado mediante tarjeta de crédito.');
INSERT INTO metodo_pago (nombre, descripcion) VALUES ('Transferencia Bancaria', 'Pago realizado mediante transferencia bancaria.');

INSERT INTO transaccion (fecha, hora, monto_total, estado, id_usuario, id_item, id_metodo_pago_fk) VALUES ('12/01/2026', '14:35:20', 15000, 'Completada', 1, 1, 1);
INSERT INTO transaccion (fecha, hora, monto_total, estado, id_usuario, id_item, id_metodo_pago_fk) VALUES ('28/02/2026', '18:10:45', 85000, 'Completada', 2, 2, 2);
INSERT INTO transaccion (fecha, hora, monto_total, estado, id_usuario, id_item, id_metodo_pago_fk) VALUES ('03/03/2026', '09:25:12', 9500, 'Pendiente', 3, 3, 3);
INSERT INTO transaccion (fecha, hora, monto_total, estado, id_usuario, id_item, id_metodo_pago_fk) VALUES ('17/04/2026', '21:48:30', 120000, 'Completada', 4, 4, 2);
INSERT INTO transaccion (fecha, hora, monto_total, estado, id_usuario, id_item, id_metodo_pago_fk) VALUES ('09/05/2026', '11:05:18', 18000, 'Cancelada', 5, 5, 1);