CREATE DATABASE pedidos;

USE pedidos;

CREATE TABLE pedidos(
	id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL,
    apellido VARCHAR(255) NOT NULL,
    direccion  VARCHAR(100) NOT NULL,
    plato VARCHAR(50) NOT NULL,
    precio VARCHAR(50) NOT NULL
    
    )ENGINE=InnoDB;
    
    INSERT INTO pedidos VALUES (1,'Victor ','Perez','carrera 12 # 34-15','15','Efectivo');