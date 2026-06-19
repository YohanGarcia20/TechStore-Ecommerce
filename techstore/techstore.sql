CREATE DATABASE ms_usuarios;
CREATE DATABASE ms_productos;
CREATE DATABASE ms_pedidos;
CREATE DATABASE ms_pagos;
CREATE DATABASE ms_envios;

USE ms_usuarios;
CREATE TABLE usuarios(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    correo VARCHAR(150) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    telefono VARCHAR(20),
    direccion VARCHAR(255)
);
INSERT INTO usuarios(nombre, apellido, correo, password, telefono, direccion) VALUES
('Benjamin', 'Canales', 'be.canaless@duocuc.cl','123456', '987654321', 'Santiago'),
('Yohan', 'Garcia', 'yoh.garcia@duocuc.cl','654321', '123456789', 'Concepcion');

USE ms_productos;
CREATE TABLE productos(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    descripcion VARCHAR(500),
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    categoria_id BIGINT NOT NULL
);
INSERT INTO productos(nombre, descripcion, precio, stock, categoria_id) VALUES
('Laptop Gamer ASUS','RTX 4060',1200000,10,1),
('iPhone 15','128GB',950000,20,2),
('Mouse Logitech G502','Gaming',45000,50,3);

USE ms_pedidos;
CREATE TABLE pedidos(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    fecha_pedido DATETIME DEFAULT CURRENT_TIMESTAMP,
    total DECIMAL(10,2),
    estado VARCHAR(50)
);
USE ms_pagos;
CREATE TABLE pagos(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pedido_id BIGINT NOT NULL,
    monto DECIMAL(10,2),
    metodo_pago VARCHAR(50),
    estado_pago VARCHAR(50),
    fecha_pago DATETIME
);
USE ms_envios;
CREATE TABLE envios(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pedido_id BIGINT NOT NULL,
    direccion VARCHAR(255),
    empresa_transporte VARCHAR(100),
    estado VARCHAR(50),
    fecha_envio DATETIME
);