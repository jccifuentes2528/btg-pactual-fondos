--sql

DROP DATABASE IF EXISTS BTG;
CREATE DATABASE BTG;
USE BTG;

-- Tabla cliente
CREATE TABLE cliente (
    id INT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    apellidos VARCHAR(255) NOT NULL,
    ciudad VARCHAR(255) NOT NULL
);

-- Tabla producto
CREATE TABLE producto (
    id INT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    tipoProducto VARCHAR(255) NOT NULL
);

-- Tabla sucursal
CREATE TABLE sucursal (
    id INT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    ciudad VARCHAR(255) NOT NULL
);

-- Tabla inscripcion (relación Cliente-Producto)
CREATE TABLE inscripcion (
    idProducto INT,
    idCliente INT,
    PRIMARY KEY (idProducto, idCliente),
    FOREIGN KEY (idProducto) REFERENCES producto(id),
    FOREIGN KEY (idCliente) REFERENCES cliente(id)
);

-- Tabla disponibilidad (relación Sucursal-Producto)
CREATE TABLE disponibilidad (
    idSucursal INT,
    idProducto INT,
    PRIMARY KEY (idSucursal, idProducto),
    FOREIGN KEY (idSucursal) REFERENCES sucursal(id),
    FOREIGN KEY (idProducto) REFERENCES producto(id)
);

-- Tabla visitan (relación Cliente-Sucursal)
CREATE TABLE visitan (
    idSucursal INT,
    idCliente INT,
    fechaVisita DATE NOT NULL,
    PRIMARY KEY (idSucursal, idCliente),
    FOREIGN KEY (idSucursal) REFERENCES sucursal(id),
    FOREIGN KEY (idCliente) REFERENCES cliente(id)
);

-- Inserción de datos de prueba

-- Clientes
INSERT INTO cliente (id, nombre, apellidos, ciudad) VALUES
(1, 'Juan', 'Perez', 'Madrid'),
(2, 'Maria', 'Gomez', 'Barcelona'),
(3, 'Carlos', 'Ruiz', 'Valencia'),
(4, 'Ana', 'Lopez', 'Sevilla'),
(5, 'Pedro', 'Garcia', 'Madrid');

-- Productos
INSERT INTO producto (id, nombre, tipoProducto) VALUES
(101, 'Cuenta Corriente', 'Bancario'),
(102, 'Hipoteca Fija', 'Credito'),
(103, 'Fondo Inversion', 'Inversion'),
(104, 'Seguro Hogar', 'Seguro'),
(105, 'Prestamo Personal', 'Credito'),
(106, 'Tarjeta Credito Oro', 'Bancario');

-- Sucursales
INSERT INTO sucursal (id, nombre, ciudad) VALUES
(1, 'Sucursal Centro', 'Madrid'),
(2, 'Sucursal Eixample', 'Barcelona'),
(3, 'Sucursal Ruzafa', 'Valencia'),
(4, 'Sucursal Triana', 'Sevilla'),
(5, 'Sucursal Norte', 'Madrid');

-- Inscripciones de clientes a productos
INSERT INTO inscripcion (idProducto, idCliente) VALUES
(101, 1), -- Juan tiene Cuenta Corriente
(102, 1), -- Juan tiene Hipoteca Fija
(103, 2), -- Maria tiene Fondo Inversion
(104, 3), -- Carlos tiene Seguro Hogar
(105, 4), -- Ana tiene Prestamo Personal
(106, 5), -- Pedro tiene Tarjeta Credito Oro
(101, 5); -- Pedro tiene Cuenta Corriente

-- Disponibilidad de productos en sucursales
INSERT INTO disponibilidad (idSucursal, idProducto) VALUES
(1, 101), -- Cuenta Corriente en Sucursal Centro (Madrid)
(1, 102), -- Hipoteca Fija en Sucursal Centro (Madrid)
(2, 103), -- Fondo Inversion en Sucursal Eixample (Barcelona)
(3, 104), -- Seguro Hogar en Sucursal Ruzafa (Valencia)
(4, 105), -- Prestamo Personal en Sucursal Triana (Sevilla)
(5, 106), -- Tarjeta Credito Oro en Sucursal Norte (Madrid)
(1, 106); -- Tarjeta Credito Oro también en Sucursal Centro (Madrid)

-- Visitas de clientes a sucursales
INSERT INTO visitan (idSucursal, idCliente, fechaVisita) VALUES
(1, 1, '2023-01-15'), -- Juan visita Sucursal Centro
(5, 1, '2023-02-20'), -- Juan visita Sucursal Norte
(2, 2, '2023-03-10'), -- Maria visita Sucursal Eixample
(3, 3, '2023-04-05'), -- Carlos visita Sucursal Ruzafa
(4, 4, '2023-05-22'), -- Ana visita Sucursal Triana
(1, 5, '2023-06-01'); -- Pedro visita Sucursal Centro
