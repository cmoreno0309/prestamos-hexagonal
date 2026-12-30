CREATE DATABASE prestamos;
GO
USE prestamos;
GO
CREATE TABLE prestamo (
    id             VARCHAR(36)   NOT NULL PRIMARY KEY,
    dni            CHAR(8)       NOT NULL,
    sueldo_mensual DECIMAL(12,2) NOT NULL,
    monto          DECIMAL(12,2) NOT NULL,
    tiene_deudas   BIT           NOT NULL,
    estado         VARCHAR(10)   NOT NULL,
    motivos        NVARCHAR(500) NOT NULL
);
GO