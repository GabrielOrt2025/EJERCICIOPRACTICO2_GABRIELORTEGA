/*Se crea la base de datos */
DROP SCHEMA IF EXISTS cine2;
DROP USER IF EXISTS usuario_prueba;
CREATE SCHEMA cine2;

/* Usuario para la base de datos */
CREATE USER 'usuario_prueba'@'%' IDENTIFIED BY 'Usuar1o_Clave.';
GRANT ALL PRIVILEGES ON cine2.* TO 'usuario_prueba'@'%';
FLUSH PRIVILEGES;

USE cine2;

/* Tabla de género de películas */
CREATE TABLE genero (
  id_genero INT NOT NULL AUTO_INCREMENT,
  descripcion VARCHAR(30) NOT NULL,
  ruta_imagen VARCHAR(1024),
  activo BOOLEAN,
  PRIMARY KEY (id_genero)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/* Tabla de películas */
CREATE TABLE pelicula (
  id_pelicula INT NOT NULL AUTO_INCREMENT,
  id_genero INT NOT NULL,
  titulo VARCHAR(50) NOT NULL,
  sinopsis VARCHAR(1600),
  precio_entrada DOUBLE,
  boletos_disponibles INT,
  ruta_imagen VARCHAR(1024),
  activo BOOLEAN,
  PRIMARY KEY (id_pelicula),
  FOREIGN KEY fk_pelicula_genero (id_genero) REFERENCES genero(id_genero)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/* Tabla de usuarios (clientes o empleados) */
CREATE TABLE usuario (
  id_usuario INT NOT NULL AUTO_INCREMENT,
  username VARCHAR(20) NOT NULL,
  password VARCHAR(512) NOT NULL,
  nombre VARCHAR(20) NOT NULL,
  apellidos VARCHAR(30) NOT NULL,
  correo VARCHAR(75),
  telefono VARCHAR(15),
  ruta_imagen VARCHAR(1024),
  activo BOOLEAN,
  PRIMARY KEY (id_usuario)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/* Facturas -> entradas compradas */
CREATE TABLE factura (
  id_factura INT NOT NULL AUTO_INCREMENT,
  id_usuario INT NOT NULL,
  fecha DATE,
  total DOUBLE,
  estado INT, /* 1 = Activa, 2 = Pagada, 3 = Anulada */
  PRIMARY KEY (id_factura),
  FOREIGN KEY fk_factura_usuario (id_usuario) REFERENCES usuario(id_usuario)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/* Ventas -> detalle de boletos por película */
CREATE TABLE venta (
  id_venta INT NOT NULL AUTO_INCREMENT,
  id_factura INT NOT NULL,
  id_pelicula INT NOT NULL,
  precio DOUBLE,
  cantidad INT,
  PRIMARY KEY (id_venta),
  FOREIGN KEY fk_ventas_factura (id_factura) REFERENCES factura(id_factura),
  FOREIGN KEY fk_ventas_pelicula (id_pelicula) REFERENCES pelicula(id_pelicula)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/* Roles para control de acceso */
CREATE TABLE rol (
  id_rol INT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(20),
  id_usuario INT,
  PRIMARY KEY (id_rol),
  FOREIGN KEY fk_rol_usuario (id_usuario) REFERENCES usuario(id_usuario)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/* Rutas con roles */
CREATE TABLE request_matcher (
    id_request_matcher INT AUTO_INCREMENT NOT NULL,
    pattern VARCHAR(255) NOT NULL,
    role_name VARCHAR(50) NOT NULL,
    PRIMARY KEY (id_request_matcher)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE request_matcher_all (
    id_request_matcher INT AUTO_INCREMENT NOT NULL,
    pattern VARCHAR(255) NOT NULL,
    PRIMARY KEY (id_request_matcher)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/* Datos de ejemplo */
INSERT INTO usuario (username,password,nombre,apellidos,correo,telefono,ruta_imagen,activo) VALUES 
('juan','$2a$10$P1.w58XvnaYQUQgZUCk4aO/RTRl8EValluCqB3S2VMLTbRt.tlre.','Juan','Castro Mora','jcastro@gmail.com','4556-8978','https://upload.wikimedia.org/wikipedia/commons/2/2a/Juan_Diego_Madrigal.jpg',true),
('rebeca','$2a$10$GkEj.ZzmQa/aEfDmtLIh3udIH5fMphx/35d0EYeqZL5uzgCJ0lQRi','Rebeca','Contreras Mora','acontreras@gmail.com','5456-8789','https://upload.wikimedia.org/wikipedia/commons/0/06/Photo_of_Rebeca_Arthur.jpg',true),
('pedro','$2a$10$koGR7eS22Pv5KdaVJKDcge04ZB53iMiw76.UjHPY.XyVYlYqXnPbO','Pedro','Mena Loria','lmena@gmail.com','7898-8936','https://upload.wikimedia.org/wikipedia/commons/f/fd/Eduardo_de_Pedro_2019.jpg',true);

/* Géneros */
INSERT INTO genero (descripcion,ruta_imagen,activo) VALUES
('Acción','https://upload.wikimedia.org/wikipedia/commons/8/89/Action_movie.jpg',true),
('Comedia','https://upload.wikimedia.org/wikipedia/commons/e/e7/Comedy_icon.png',true),
('Drama','https://upload.wikimedia.org/wikipedia/commons/1/12/Drama_icon.jpg',true),
('Ciencia Ficción','https://upload.wikimedia.org/wikipedia/commons/c/cf/Science_fiction_icon.jpg',true);

/* Películas */
INSERT INTO pelicula (id_genero,titulo,sinopsis,precio_entrada,boletos_disponibles,ruta_imagen,activo) VALUES
(1,'Misión Imposible','Película de acción con Tom Cruise.',3500,100,'https://upload.wikimedia.org/wikipedia/en/2/2e/Mission_Impossible_Fallout.jpg',true),
(1,'Rápidos y Furiosos','Carreras y acción sin límites.',3200,150,'https://upload.wikimedia.org/wikipedia/en/d/d6/F9_Film_Poster.jpg',true),
(2,'Son Como Niños','Comedia familiar.',3000,200,'https://upload.wikimedia.org/wikipedia/en/1/1c/Grown_Ups_poster.jpg',true),
(3,'El Padrino','Drama criminal clásico.',4000,50,'https://upload.wikimedia.org/wikipedia/en/1/1c/Godfather_ver1.jpg',true),
(4,'Interestelar','Viajes espaciales y ciencia ficción.',4500,80,'https://upload.wikimedia.org/wikipedia/en/b/bc/Interstellar_film_poster.jpg',true);

/* Facturas */
INSERT INTO factura (id_usuario,fecha,total,estado) VALUES
(1,'2025-08-01',7000,2),
(2,'2025-08-02',13500,1);

/* Ventas */
INSERT INTO venta (id_factura,id_pelicula,precio,cantidad) VALUES
(1,1,3500,2),
(2,5,4500,3);

/* Roles */
INSERT INTO rol (nombre,id_usuario) VALUES
('ROLE_ADMIN',1),
('ROLE_VENDEDOR',1),
('ROLE_USER',1),
('ROLE_VENDEDOR',2),
('ROLE_USER',2),
('ROLE_USER',3);

/* Request matcher */
INSERT INTO request_matcher (pattern, role_name) VALUES
('/pelicula/nueva','ADMIN'),
('/pelicula/guardar','ADMIN'),
('/pelicula/modificar/**','ADMIN'),
('/pelicula/eliminar/**','ADMIN'),
('/genero/nuevo','ADMIN'),
('/genero/guardar','ADMIN'),
('/genero/modificar/**','ADMIN'),
('/genero/eliminar/**','ADMIN'),
('/usuario/nuevo','ADMIN'),
('/usuario/guardar','ADMIN'),
('/usuario/modificar/**','ADMIN'),
('/usuario/eliminar/**','ADMIN'),
('/reportes/**','ADMIN'),
('/pelicula/listado','VENDEDOR'),
('/genero/listado','VENDEDOR'),
('/usuario/listado','VENDEDOR'),
('/facturar/carrito','USER');

/* Rutas públicas */
INSERT INTO request_matcher_all (pattern) VALUES
('/'),
('/index'),
('/errores/**'),
('/carrito/**'),
('/registro/**'),
('/js/**'),
('/webjars/**');
