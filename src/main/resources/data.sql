-- ===========================
-- ESTADOS
-- ===========================
INSERT INTO estado (id, ambito, nombre_estado)
VALUES (1, 'Orden de Inspeccion', 'Finalizada');

INSERT INTO estado (id, ambito, nombre_estado)
VALUES (2, 'Orden de Inspeccion', 'En Progreso');

-- ===========================
-- ROLES
-- ===========================
INSERT INTO rol (id, nombre_rol, descripcion_rol)
VALUES (1, 'responsable de reparación', 'Encargado de reparaciones');

-- ===========================
-- EMPLEADOS
-- ===========================
INSERT INTO empleado (id, nombre, apellido, mail, telefono, rol_id)
VALUES (1, 'Juan', 'Pérez', 'juan@demo.com', '123456', 1);

INSERT INTO empleado (id, nombre, apellido, mail, telefono, rol_id)
VALUES (2, 'Ana', 'Gómez', 'ana@demo.com', '7891011', 1);

-- ===========================
-- ORDENES DE INSPECCION
-- ===========================
INSERT INTO orden_inspeccion (id, numero_orden, fecha_hora_inicio, empleado_id, estacion_id)
VALUES (1, 1001, CURRENT_TIMESTAMP, 1, NULL);

INSERT INTO orden_inspeccion (id, numero_orden, fecha_hora_inicio, empleado_id, estacion_id)
VALUES (2, 1002, CURRENT_TIMESTAMP, 2, NULL);

-- ===========================
-- CAMBIOS DE ESTADO (orden 1 en progreso)
-- ===========================
INSERT INTO cambio_estado (id, fecha_hora_inicio, estado_id, responsable_inspeccion_id, orden_id)
VALUES (1, CURRENT_TIMESTAMP, 2, 1, 1);

-- ===========================
-- CAMBIOS DE ESTADO (orden 2 en progreso)
-- ===========================
INSERT INTO cambio_estado (id, fecha_hora_inicio, estado_id, responsable_inspeccion_id, orden_id)
VALUES (2, CURRENT_TIMESTAMP, 2, 2, 2);
