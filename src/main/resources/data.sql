-- Parking lots
INSERT INTO parking_lot (lot_id, location, capacity, occupied) VALUES
('14659275-6fb9-43cd-a235-fc83034bb3d5', 'Tuguegarao City Mall, Basement 1', 50, 2),
('d31eee29-869c-461e-99f7-8b613ae3ed7a', 'Cagayan Provincial Capitol, Open Lot', 30, 1),
('5dae85dc-f548-42d8-a038-e08d50798b9e', 'Alibago Public Market', 5, 0),
('cb73cbc9-6a49-4ef4-a115-337d6b7fecb4', 'Ilagan City Hall Parking', 2, 2);

-- Vehicles
INSERT INTO vehicle (plate_no, type, owner_name) VALUES
('ABC-1234', 'CAR',        'Juan Dela Cruz'),
('NBC-5678', 'CAR',        'Maria Santos'),
('MC-1001',  'MOTORCYCLE', 'Pedro Reyes'),
('MC-2002',  'MOTORCYCLE', 'Ana Garcia'),
('TRK-9001', 'TRUCK',      'Jose Mendoza'),
('XYZ-4321', 'CAR',        'Liza Bautista'),
('DEF-7788', 'CAR',        'Mark Villanueva');

INSERT INTO parking_occupancy (occupancy_id, lot_id, license_plate, entry_time, exit_time) VALUES
-- Currently parked
('ed2bf984-b964-4827-80e6-c4b76573c926', '14659275-6fb9-43cd-a235-fc83034bb3d5', 'ABC-1234', TIMESTAMP WITH TIME ZONE '2026-12-12 08:15:00+08:00', NULL),
('0dcb4ee9-9ff1-47b9-ad14-2c500463b0f5', '14659275-6fb9-43cd-a235-fc83034bb3d5', 'MC-1001',  TIMESTAMP WITH TIME ZONE '2026-12-12 09:30:00+08:00', NULL),
('35e482bf-75c3-48ce-99f9-733ede6e568e', 'd31eee29-869c-461e-99f7-8b613ae3ed7a', 'TRK-9001', TIMESTAMP WITH TIME ZONE '2026-12-12 07:45:00+08:00', NULL),
('0de50491-b1ea-43ea-928e-6e627c777f90', 'cb73cbc9-6a49-4ef4-a115-337d6b7fecb4', 'NBC-5678', TIMESTAMP WITH TIME ZONE '2026-12-12 10:00:00+08:00', NULL),
('ae059eaf-622d-427d-9a59-7d548bdd4fe5', 'cb73cbc9-6a49-4ef4-a115-337d6b7fecb4', 'MC-2002',  TIMESTAMP WITH TIME ZONE '2026-12-12 10:20:00+08:00', NULL),

-- History
('60fb3b70-100d-4ec5-9e30-f8c26dde55ca', '14659275-6fb9-43cd-a235-fc83034bb3d5', 'XYZ-4321', TIMESTAMP WITH TIME ZONE '2026-12-11 13:00:00+08:00', TIMESTAMP WITH TIME ZONE '2026-12-11 16:30:00+08:00'),
('a681f47c-30a7-4f8b-a0b6-a31fa0a29313', '5dae85dc-f548-42d8-a038-e08d50798b9e', 'DEF-7788', TIMESTAMP WITH TIME ZONE '2026-12-11 08:00:00+08:00', TIMESTAMP WITH TIME ZONE '2026-12-11 09:10:00+08:00'),
('e6d67ffb-2c6a-48dd-9855-8452919d24c6', 'd31eee29-869c-461e-99f7-8b613ae3ed7a', 'ABC-1234', TIMESTAMP WITH TIME ZONE '2026-12-10 14:00:00+08:00', TIMESTAMP WITH TIME ZONE '2026-12-10 18:45:00+08:00');
