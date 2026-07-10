CREATE TABLE IF NOT EXISTS categoria (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    descripcion VARCHAR(200) NOT NULL
);

CREATE TABLE IF NOT EXISTS item (
    id_item INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    descripcion VARCHAR(200) NOT NULL,
    rareza VARCHAR(20) NOT NULL,
    precio INT NOT NULL,
    stock INT NOT NULL,
    estado VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS juego (
    id_juego INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    descripcion VARCHAR(200) NOT NULL,
    desarrollador VARCHAR(50) NOT NULL,
    fecha_lanzamiento VARCHAR(10) NOT NULL
);

CREATE TABLE IF NOT EXISTS categorias (
    id_categorias INT AUTO_INCREMENT PRIMARY KEY,
    id_item_fk INT,
    id_categoria_fk INT,
    CONSTRAINT fk_categorias_item FOREIGN KEY (id_item_fk) REFERENCES item(id_item) ON DELETE SET NULL,
    CONSTRAINT fk_categorias_categoria FOREIGN KEY (id_categoria_fk) REFERENCES categoria(id_categoria) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS imagen (
    id_imagen INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    url VARCHAR(100) NOT NULL,
    descripcion VARCHAR(200) NOT NULL,
    id_item_fk INT,
    CONSTRAINT fk_imagen_item FOREIGN KEY (id_item_fk) REFERENCES item(id_item) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS items (
    id_items INT AUTO_INCREMENT PRIMARY KEY,
    id_juego_fk INT,
    id_item_fk INT,
    CONSTRAINT fk_items_juego FOREIGN KEY (id_juego_fk) REFERENCES juego(id_juego) ON DELETE SET NULL,
    CONSTRAINT fk_items_item FOREIGN KEY (id_item_fk) REFERENCES item(id_item) ON DELETE SET NULL
);

INSERT INTO categoria (nombre, descripcion) VALUES ('Skin', 'Apariencia cosmética que modifica el aspecto visual de un arma o personaje.');
INSERT INTO categoria (nombre, descripcion) VALUES ('Arma', 'Objeto utilizado por el jugador durante la partida.');
INSERT INTO categoria (nombre, descripcion) VALUES ('Cosmético', 'Elemento visual que personaliza personajes o equipamiento sin afectar la jugabilidad.');
INSERT INTO categoria (nombre, descripcion) VALUES ('Mod', 'Mejora o modificación que altera las estadísticas o habilidades de un objeto.');
INSERT INTO categoria (nombre, descripcion) VALUES ('Coleccionable', 'Objeto especial obtenido mediante eventos, cajas o recompensas del juego.');

INSERT INTO item (nombre, descripcion, rareza, precio, stock, estado) VALUES ('AK-47 | Redline', 'Skin para el rifle AK-47 con diseño rojo y negro.', 'Clasificado', 15000, 3, 'Disponible');
INSERT INTO item (nombre, descripcion, rareza, precio, stock, estado) VALUES ('Phantom Assassin Arcana', 'Aspecto exclusivo para Phantom Assassin con efectos especiales.', 'Arcana', 85000, 1, 'Disponible');
INSERT INTO item (nombre, descripcion, rareza, precio, stock, estado) VALUES ('Metal Facemask Skin', 'Skin cosmética para la máscara metálica.', 'Raro', 9500, 5, 'Disponible');
INSERT INTO item (nombre, descripcion, rareza, precio, stock, estado) VALUES ('Australium Rocket Launcher', 'Lanzacohetes Australium de aspecto dorado.', 'Extraño', 120000, 2, 'Disponible');
INSERT INTO item (nombre, descripcion, rareza, precio, stock, estado) VALUES ('Blind Rage', 'Mod que aumenta la fuerza de habilidad a cambio de eficiencias.', 'Raro', 18000, 4, 'Disponible');

INSERT INTO juego (nombre, descripcion, desarrollador, fecha_lanzamiento) VALUES ('Counter-Strike 2', 'Shooter competitivo con mercado de skins', 'Valve', '27/09/2023');
INSERT INTO juego (nombre, descripcion, desarrollador, fecha_lanzamiento) VALUES ('Dota 2', 'MOBA con objetos cosméticos intercambiables', 'Valve', '09/07/2013');
INSERT INTO juego (nombre, descripcion, desarrollador, fecha_lanzamiento) VALUES ('Rust', 'Juego de supervivencia con skins para objetos', 'Facepunch Studios', '08/02/2018');
INSERT INTO juego (nombre, descripcion, desarrollador, fecha_lanzamiento) VALUES ('Team Fortress 2', 'Shooter con armas y cosméticos comerciables', 'Valve', '10/10/2007');
INSERT INTO juego (nombre, descripcion, desarrollador, fecha_lanzamiento) VALUES ('Warframe', 'Juego de acción cooperativa con cosméticos y mods', 'Digital Extremes', '25/03/2013');

INSERT INTO categorias (id_categoria_fk, id_item_fk) VALUES (1, 1);
INSERT INTO categorias (id_categoria_fk, id_item_fk) VALUES (2, 2);
INSERT INTO categorias (id_categoria_fk, id_item_fk) VALUES (3, 3);
INSERT INTO categorias (id_categoria_fk, id_item_fk) VALUES (4, 4);
INSERT INTO categorias (id_categoria_fk, id_item_fk) VALUES (5, 5);

INSERT INTO imagen (nombre, url, descripcion, id_item_fk) VALUES ('AK-47 Redline Principal', '/imagenes/ak47_redline.png', 'Imagen principal de la skin AK-47 Redline.', 1);
INSERT INTO imagen (nombre, url, descripcion, id_item_fk) VALUES ('Phantom Assassin Arcana', '/imagenes/phantom_assassin_arcana.png', 'Imagen promocional del aspecto Arcana de Phantom Assassin.', 2);
INSERT INTO imagen (nombre, url, descripcion, id_item_fk) VALUES ('Metal Facemask Skin', '/imagenes/metal_facemask_skin.png', 'Vista frontal del Metal Facemask Skin.', 3);
INSERT INTO imagen (nombre, url, descripcion, id_item_fk) VALUES ('Australium Rocket Launcher', '/imagenes/australium_rocket_launcher.png', 'Imagen del Australium Rocket Launcher dorado.', 4);
INSERT INTO imagen (nombre, url, descripcion, id_item_fk) VALUES ('Blind Rage', '/imagenes/blind_rage.png', 'Imagen del mod Blind Rage de Warframe.', 5);

INSERT INTO items (id_juego_fk, id_item_fk) VALUES (1, 1);
INSERT INTO items (id_juego_fk, id_item_fk) VALUES (2, 2);
INSERT INTO items (id_juego_fk, id_item_fk) VALUES (3, 3);
INSERT INTO items (id_juego_fk, id_item_fk) VALUES (4, 4);
INSERT INTO items (id_juego_fk, id_item_fk) VALUES (5, 5);