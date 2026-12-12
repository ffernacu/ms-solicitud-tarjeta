-- 1. Crear la tabla inventario.evento
CREATE TABLE inventario.evento (
    codigo        INT IDENTITY(1,1) NOT NULL,
    codigo_saga   VARCHAR(50)       NOT NULL,
    tipo          VARCHAR(50)       NOT NULL,
    fecha_proceso VARCHAR(30)       NOT NULL,
    CONSTRAINT pk_inventario_evento PRIMARY KEY (codigo)
);
GO

-- 2. Índice recomendado para consultas rápidas por código de saga
CREATE INDEX idx_evento_codigo_saga ON inventario.evento (codigo_saga);
GO
