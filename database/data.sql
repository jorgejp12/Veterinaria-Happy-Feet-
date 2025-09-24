-- Extended data for testing: 20 products, 15 owners, 25 pets
-- (See earlier provided example; ensure lookups exist)
INSERT IGNORE INTO especies (nombre) VALUES ('Perro'), ('Gato');
INSERT IGNORE INTO razas (especie_id, nombre) VALUES (1, 'Labrador'), (1, 'Bulldog'), (1,'Pomerania'), (2, 'Siamés'), (2,'Persa');
INSERT IGNORE INTO producto_tipos (nombre) VALUES ('Medicamento'), ('Vacuna'), ('Insumo Médico'), ('Alimento');
INSERT IGNORE INTO evento_tipos (nombre) VALUES ('Vacunación'), ('Consulta'), ('Cirugía'), ('Desparasitación');
INSERT IGNORE INTO cita_estados (nombre) VALUES ('Programada'), ('En Proceso'), ('Finalizada'), ('Cancelada');

-- Proveedores
INSERT IGNORE INTO proveedores (nombre, contacto, telefono, email) VALUES
('LaboratoriosVet S.A.', 'Compras', '3001112222', 'ventas@labvet.com'),
('DistribucionesPet S.A.', 'Compras', '3002223333', 'contacto@distpet.com');

-- Inventario: 20 productos varied
INSERT INTO inventario (nombre_producto, producto_tipo_id, fabricante, lote, cantidad_stock, stock_minimo, fecha_vencimiento, precio_venta, proveedor_id) VALUES
('Amoxicilina 250mg', 1, 'Farmacorp', 'L-2025-001', 50, 10, '2026-08-01', 25.00, 1),
('Vacuna Rabia 1ml', 2, 'VacunCo', 'V-2024-34', 30, 5, '2025-12-31', 40.00, 1),
('Jeringa 5ml', 3, 'MediTools', 'JT-100', 200, 50, '2030-01-01', 1.50, 1),
('Ivermectina 1%', 1, 'VetLabs', 'IV-2024-05', 40, 5, '2026-05-01', 15.00, 2),
('Antiséptico povidona', 3, 'Sanitex', 'PV-10', 100, 20, '2028-01-01', 8.00, 2),
('Vacuna Distemper', 2, 'VacunCo', 'V-2024-56', 25, 5, '2026-11-30', 45.00, 1),
('Analgésico X', 1, 'PharmaX', 'AX-77', 60, 10, '2027-02-15', 12.50, 1),
('Anti-inflamatorio Y', 1, 'PharmaY', 'AY-88', 30, 8, '2026-09-10', 18.00, 2),
('Alimento Premium 5kg', 4, 'PetFoods', 'AF-500', 40, 5, NULL, 120.00, 2),
('Bandas elásticas', 3, 'MediTools', 'BE-01', 150, 30, '2030-01-01', 0.50, 1),
('Suturas 3/0', 3, 'SutureCo', 'S-300', 80, 10, '2029-04-01', 3.00, 2),
('Desparasitante Oral', 1, 'DespaCo', 'D-2023-11', 35, 5, '2026-06-20', 22.00, 1),
('Vacuna Leptospirosis', 2, 'VacunCo', 'V-2024-89', 20, 5, '2025-10-10', 50.00, 1),
('Guantes Nitrilo', 3, 'MediTools', 'GN-10', 300, 50, '2030-01-01', 0.20, 2),
('Suero 500ml', 3, 'IVFluids', 'SU-500', 60, 10, '2025-12-01', 7.50, 2),
('Antihistamínico Z', 1, 'AllerPharm', 'AZ-01', 25, 5, '2026-03-15', 9.00, 1),
('Collar de adiestramiento', 4, 'PetEquip', 'CA-10', 15, 2, NULL, 35.00, 2),
('Shampoo medicado', 3, 'BathPet', 'SH-01', 45, 10, '2027-07-01', 14.00, 1),
('Termómetro digital', 3, 'MedTools', 'TD-01', 10, 2, NULL, 22.00, 2),
('Mascarilla quirúrgica', 3, 'SafeMed', 'MQ-01', 500, 100, '2030-01-01', 0.10, 2);

-- Dueños: 15 registros
INSERT INTO duenos (nombre_completo, documento_identidad, direccion, telefono, email, contacto_emergencia) VALUES
('María Pérez', '8054123', 'Calle 10 #5-20', '3121112222', 'maria.perez@example.com', 'Juan Pérez - 3009998888'),
('Carlos López', '9012345', 'Carrera 7 #9-45', '3001110001', 'carlos.lopez@example.com', 'Ana López - 3001110002'),
('Laura Gómez', '8012345', 'Calle 20 #10-10', '3002220001', 'laura.gomez@example.com', 'Miguel Gómez - 3002220002'),
('Andrés Ramírez', '7023456', 'Av 5 #34-21', '3003330001', 'andres.ramirez@example.com', 'Paula Ramírez - 3003330002'),
('Lucía Torres', '6034567', 'Calle 3 #1-01', '3004440001', 'lucia.torres@example.com', 'Diego Torres - 3004440002'),
('Pedro Martínez', '5045678', 'Carrera 10 #5-50', '3005550001', 'pedro.martinez@example.com', 'Sonia Martínez - 3005550002'),
('Sofía Herrera', '4056789', 'Calle 6 #2-11', '3006660001', 'sofia.herrera@example.com', 'Luis Herrera - 3006660002'),
('Jorge Pinzón', '3001768751', 'Calle 1 #1-1', '3001768751', 'jorgeperrin53@gmail.com', 'Familia - 3001768751'),
('Natalia Ruiz', '2067890', 'Carrera 2 #3-20', '3007770001', 'natalia.ruiz@example.com', 'Carlos Ruiz - 3007770002'),
('Daniel Castro', '1078901', 'Av 20 #30-10', '3008880001', 'daniel.castro@example.com', 'Laura Castro - 3008880002'),
('Valentina Ríos', '2089012', 'Calle 8 #9-09', '3009990001', 'valentina.rios@example.com', 'Andrés Ríos - 3009990002'),
('Mateo Silva', '3090123', 'Carrera 9 #11-11', '3010001001', 'mateo.silva@example.com', 'María Silva - 3010001002'),
('Isabella Cruz', '4101234', 'Calle 12 #4-04', '3011111001', 'isabella.cruz@example.com', 'Pedro Cruz - 3011111002'),
('Tomás Vega', '5112345', 'Carrera 11 #6-06', '3012222001', 'tomas.vega@example.com', 'Marta Vega - 3012222002'),
('Elena Blanco', '6123456', 'Calle 14 #7-07', '3013333001', 'elena.blanco@example.com', 'Sergio Blanco - 3013333002');

-- Mascotas: 25 registros (asociadas a dueños anteriores)
INSERT INTO mascotas (dueno_id, nombre, raza_id, fecha_nacimiento, sexo, peso_actual, numero_microchip, url_foto) VALUES
(1, 'Rex', 1, '2019-06-15', 'Macho', 18.50, 'MC-10001', 'http://example.com/fotos/rex.jpg'),
(2, 'Luna', 1, '2020-03-22', 'Hembra', 7.20, 'MC-10002', NULL),
(3, 'Misu', 4, '2018-11-11', 'Hembra', 4.50, 'MC-10003', NULL),
(4, 'Thor', 2, '2017-01-05', 'Macho', 28.00, 'MC-10004', NULL),
(5, 'Nina', 5, '2021-07-20', 'Hembra', 3.80, 'MC-10005', NULL),
(6, 'Boby', 1, '2016-09-09', 'Macho', 22.00, 'MC-10006', NULL),
(7, 'Kira', 3, '2015-12-12', 'Hembra', 2.50, 'MC-10007', NULL),
(8, 'Oso', 1, '2022-02-02', 'Macho', 12.00, 'MC-10008', NULL),
(9, 'Mia', 4, '2019-05-05', 'Hembra', 5.50, 'MC-10009', NULL),
(10, 'Rocky', 1, '2018-08-08', 'Macho', 20.00, 'MC-10010', NULL),
(11, 'Lola', 2, '2020-10-10', 'Hembra', 6.00, 'MC-10011', NULL),
(12, 'Simba', 1, '2017-04-04', 'Macho', 25.50, 'MC-10012', NULL),
(13, 'Zoe', 5, '2021-01-01', 'Hembra', 3.20, 'MC-10013', NULL),
(14, 'Max', 1, '2016-06-06', 'Macho', 30.00, 'MC-10014', NULL),
(15, 'Coco', 4, '2019-09-09', 'Hembra', 4.80, 'MC-10015', NULL),
(16, 'Paco', 1, '2015-03-03', 'Macho', 27.00, 'MC-10016', NULL),
(17, 'Bella', 2, '2018-12-12', 'Hembra', 8.00, 'MC-10017', NULL),
(18, 'Toby', 1, '2020-02-02', 'Macho', 10.00, 'MC-10018', NULL),
(19, 'Momo', 3, '2014-07-07', 'Macho', 2.20, 'MC-10019', NULL),
(20, 'Ruby', 5, '2022-11-11', 'Hembra', 3.00, 'MC-10020', NULL),
(21, 'Gizmo', 1, '2013-05-05', 'Macho', 4.00, 'MC-10021', NULL),
(22, 'Pepper', 4, '2019-02-02', 'Hembra', 5.00, 'MC-10022', NULL),
(23, 'Nico', 1, '2011-11-11', 'Macho', 35.00, 'MC-10023', NULL),
(24, 'Sasha', 2, '2016-08-08', 'Hembra', 7.80, 'MC-10024', NULL),
(25, 'Duke', 1, '2012-12-12', 'Macho', 40.00, 'MC-10025', NULL);

-- Example factura and items
INSERT INTO facturas (dueno_id, fecha_emision, subtotal, impuestos, total)
VALUES (1, NOW(), 100.00, 19.00, 119.00);

INSERT INTO items_factura (factura_id, producto_id, servicio_descripcion, cantidad, precio_unitario, subtotal)
VALUES (1, 1, NULL, 2, 25.00, 50.00), (1, NULL, 'Consulta general', 1, 50.00, 50.00);
