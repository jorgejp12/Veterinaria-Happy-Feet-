-- Lookup data
INSERT INTO especies (nombre) VALUES ('Perro'), ('Gato');

INSERT INTO razas (especie_id, nombre) VALUES (1, 'Labrador'), (1, 'Bulldog'), (2, 'Siamés');

INSERT INTO producto_tipos (nombre) VALUES ('Medicamento'), ('Vacuna'), ('Insumo Médico'), ('Alimento');

INSERT INTO evento_tipos (nombre) VALUES ('Vacunación'), ('Consulta'), ('Cirugía'), ('Desparasitación');

INSERT INTO cita_estados (nombre) VALUES ('Programada'), ('En Proceso'), ('Finalizada'), ('Cancelada');

-- Proveedores
INSERT INTO proveedores (nombre, contacto, telefono, email) VALUES
('LaboratoriosVet S.A.', 'Compras', '3001112222', 'ventas@labvet.com');

-- Inventario ejemplo
INSERT INTO inventario (nombre_producto, producto_tipo_id, fabricante, lote, cantidad_stock, stock_minimo, fecha_vencimiento, precio_venta, proveedor_id)
VALUES
('Amoxicilina 250mg', 1, 'Farmacorp', 'L-2025-001', 50, 10, '2026-08-01', 25.00, 1),
('Vacuna Rabia 1ml', 2, 'VacunCo', 'V-2024-34', 30, 5, '2025-12-31', 40.00, 1),
('Jeringa 5ml', 3, 'MediTools', 'JT-100', 200, 50, '2030-01-01', 1.50, 1);

-- Dueno y mascota ejemplo
INSERT INTO duenos (nombre_completo, documento_identidad, direccion, telefono, email, contacto_emergencia)
VALUES ('María Pérez', '8054123', 'Calle 10 #5-20', '3121112222', 'maria.perez@example.com', 'Juan Pérez - 3009998888');

INSERT INTO mascotas (dueno_id, nombre, raza_id, fecha_nacimiento, sexo, peso_actual, numero_microchip, url_foto)
VALUES (1, 'Rex', 1, '2019-06-15', 'Macho', 18.50, 'MC-10001', 'http://example.com/fotos/rex.jpg');

-- Cita ejemplo
INSERT INTO citas (mascota_id, fecha_hora, motivo, estado_id, veterinario_asignado)
VALUES (1, '2025-09-25 09:00:00', 'Consulta por infección de piel', 1, 'Dr. Gómez');

-- Factura ejemplo
INSERT INTO facturas (dueno_id, fecha_emision, subtotal, impuestos, total)
VALUES (1, '2025-09-16 10:00:00', 100.00, 19.00, 119.00);

INSERT INTO items_factura (factura_id, producto_id, servicio_descripcion, cantidad, precio_unitario, subtotal)
VALUES (1, 1, NULL, 2, 25.00, 50.00), (1, NULL, 'Consulta general', 1, 50.00, 50.00);
