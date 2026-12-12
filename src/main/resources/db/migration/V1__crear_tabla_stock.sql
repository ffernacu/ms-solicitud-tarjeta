-- 1. Crear el esquema 'tarjeta' si aún no existe en SQL Server
IF NOT EXISTS (SELECT * FROM sys.schemas WHERE name = N'inventario')
BEGIN
    EXEC('CREATE SCHEMA [inventario]');
END
GO

-- 2. Crear la tabla tarjeta.stock con llave primaria compuesta
CREATE TABLE inventario.stock (
    codigo_agencia      VARCHAR(20) NOT NULL,
    codigo_producto     VARCHAR(20) NOT NULL,
    cantidad_disponible INT         NOT NULL DEFAULT 0,
    cantidad_reservada  INT         NOT NULL DEFAULT 0,
    CONSTRAINT pk_inventario_stock PRIMARY KEY (codigo_agencia, codigo_producto)
);
GO

-- 3. Inserción inicial de 3 registros
INSERT INTO inventario.stock (codigo_agencia, codigo_producto, cantidad_disponible, cantidad_reservada)
VALUES
    ('AG001', 'TARJ_DEBITO_CLASICA', 500, 20),
    ('AG001', 'TARJ_CREDITO_ORO',    150, 10),
    ('AG002', 'TARJ_DEBITO_CLASICA', 300,  0);
GO
