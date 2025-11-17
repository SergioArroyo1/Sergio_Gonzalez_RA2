CREATE DATABASE TechSolutions;
USE TechSolutions;


CREATE TABLE genero(
id_genero INT auto_increment PRimary KEY,
tipo VARCHAR(100));

CREATE TABLE libro(
id_libro INT auto_increment primary key,
id_genero INT,
nombre_libro VARCHAR(100),
descripcion VARCHAR(100),
FOREIGN KEY (id_genero) REFERENCES genero(id_genero) ON DELETE CASCADE ON UPDATE CASCADE);


CREATE TABLE cliente (
id_cliente INT auto_increment primary key,
id_libro INT,
nombre VARCHAR (100));

CREATE TABLE pedido (
id_pedido INT auto_increment primary key,
id_libro INT,
detalles VARCHAR(100),
FOREIGN KEY (id_libro) REFERENCES libro(id_libro) ON DELETE CASCADE ON UPDATE CASCADE);

CREATE TABLE venta (
id_venta INT auto_increment primary key,
id_pedido INT,
id_cliente Int,
descripcion_venta VARCHAR(100),
FOREIGN KEY (id_pedido) REFERENCES pedido(id_pedido) ON DELETE CASCADE ON UPDATE CASCADE,
FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente) ON DELETE CASCADE ON UPDATE CASCADE);


INSERT INTO genero (tipo) VALUES
("Accion"),
("Drama"),
("Terror");

INSERT INTO libro (id_genero, nombre_libro, descripcion) VALUES
(1, "Los Futbolisimos" , "esto es un libro de Accion"),
(2, "La casa del terror", "esto es un libro de Drama"),
(3, "Los caracones", "esto es un libro de Terror");

INSERT INTO cliente (id_libro, nombre) VALUES 
(1, "Arroyo"),
(2, "Cristian"),
(3, "Pepe");


INSERT INTO pedido(id_libro, detalles) VALUES
(1, "Compra online"),
(2, "Compra con tarjeta"),
(3, "Compra en efectivo");

INSERT INTO venta(id_pedido, id_cliente, descripcion_venta) VALUES
(1, 1, "Compra de dos libros"),
(2, 2, "Compra de un libro"),
(3, 3, "Compra de tres libros");


