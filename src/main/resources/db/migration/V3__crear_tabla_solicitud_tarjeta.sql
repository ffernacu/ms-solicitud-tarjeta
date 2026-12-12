CREATE TABLE inventario.solicitud_tarjeta (
    codigo              INT IDENTITY(1,1) NOT NULL,
    id                  VARCHAR(36)       NOT NULL,
    codigo_agencia      VARCHAR(10)       NOT NULL,
    codigo_producto     VARCHAR(20)       NOT NULL,
    codigo_cliente      VARCHAR(20)       NOT NULL,
    estado              VARCHAR(20)       NOT NULL,
    fecha_creacion      DATETIME2         NOT NULL DEFAULT SYSDATETIME(),
    fecha_actualizacion DATETIME2         NULL,

    CONSTRAINT pk_inventario_solicitud_tarjeta PRIMARY KEY (codigo),
    CONSTRAINT uq_solicitud_tarjeta_id UNIQUE (id)
);
GO