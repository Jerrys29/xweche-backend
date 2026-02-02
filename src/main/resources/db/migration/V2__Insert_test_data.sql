-- Insérer des utilisateurs de test
-- Mot de passe pour tous : "password" (hashé avec BCrypt)
INSERT INTO users (phone, name, password, role, city, avatar_url, is_verified) VALUES
('97000001', 'Jean Locataire', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'TENANT', 'Cotonou', 'https://picsum.photos/seed/tenant1/200', true),
('97000002', 'Marie Propriétaire', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'OWNER', 'Cotonou', 'https://picsum.photos/seed/owner1/200', true),
('97000003', 'Paul Agence Immo', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'OWNER', 'Porto-Novo', 'https://picsum.photos/seed/owner2/200', true),
('97000004', 'Sophie Locataire', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'TENANT', 'Abomey-Calavi', 'https://picsum.photos/seed/tenant2/200', false),
('97000005', 'Ahmed Propriétaire', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'OWNER', 'Parakou', 'https://picsum.photos/seed/owner3/200', true);

-- Insérer des propriétés de test
INSERT INTO properties (owner_id, title, price, city, district, bedrooms, living_rooms, showers, description, deposit_months, advance_months, is_available, views, saves) VALUES
(2, 'Villa moderne 3 pièces à Fidjrossè', 120000.00, 'Cotonou', 'Fidjrossè', 2, 1, 2, 'Magnifique villa moderne située dans le quartier résidentiel de Fidjrossè. Proche de toutes commodités, sécurisée 24h/24. Idéale pour famille ou couple.', 3, 2, true, 45, 8),
(2, 'Appartement 2 pièces Haie Vive', 80000.00, 'Cotonou', 'Haie Vive', 1, 1, 1, 'Joli appartement meublé au cœur de Haie Vive. Idéal pour jeune couple ou célibataire. Proche des transports et commerces.', 2, 1, true, 23, 3),
(3, 'Maison familiale 4 pièces Porto-Novo', 150000.00, 'Porto-Novo', 'Centre-ville', 3, 2, 2, 'Grande maison familiale avec jardin. Parfaite pour une famille nombreuse. Quartier calme et sécurisé.', 4, 2, true, 67, 12),
(3, 'Studio moderne Cotonou', 60000.00, 'Cotonou', 'Akpakpa', 1, 1, 1, 'Studio tout équipé dans un immeuble récent. Parfait pour étudiant ou jeune professionnel.', 2, 1, true, 34, 5),
(5, 'Villa de luxe Parakou', 200000.00, 'Parakou', 'Centre', 4, 2, 3, 'Superbe villa de standing avec piscine et jardin. Quartier huppé de Parakou.', 6, 3, true, 89, 15),
(2, 'Duplex Godomey', 95000.00, 'Abomey-Calavi', 'Godomey', 2, 1, 2, 'Duplex moderne dans une résidence sécurisée. Proche université d\'Abomey-Calavi.', 3, 2, false, 12, 2);

-- Insérer des images pour les propriétés
INSERT INTO property_images (property_id, image_url, display_order) VALUES
-- Villa Fidjrossè (id=1)
(1, 'https://picsum.photos/seed/house1main/600/400', 1),
(1, 'https://picsum.photos/seed/house1bed/600/400', 2),
(1, 'https://picsum.photos/seed/house1bath/600/400', 3),
(1, 'https://picsum.photos/seed/house1kitchen/600/400', 4),

-- Appartement Haie Vive (id=2)
(2, 'https://picsum.photos/seed/house2main/600/400', 1),
(2, 'https://picsum.photos/seed/house2bed/600/400', 2),
(2, 'https://picsum.photos/seed/house2living/600/400', 3),

-- Maison Porto-Novo (id=3)
(3, 'https://picsum.photos/seed/house3main/600/400', 1),
(3, 'https://picsum.photos/seed/house3garden/600/400', 2),
(3, 'https://picsum.photos/seed/house3bed1/600/400', 3),

-- Studio Akpakpa (id=4)
(4, 'https://picsum.photos/seed/house4main/600/400', 1),
(4, 'https://picsum.photos/seed/house4studio/600/400', 2),

-- Villa Parakou (id=5)
(5, 'https://picsum.photos/seed/house5main/600/400', 1),
(5, 'https://picsum.photos/seed/house5pool/600/400', 2),
(5, 'https://picsum.photos/seed/house5garden/600/400', 3),

-- Duplex Godomey (id=6)
(6, 'https://picsum.photos/seed/house6main/600/400', 1),
(6, 'https://picsum.photos/seed/house6duplex/600/400', 2);

-- Insérer des équipements
INSERT INTO property_amenities (property_id, amenity) VALUES
-- Villa Fidjrossè
(1, 'Climatisation'),
(1, 'Wifi'),
(1, 'Sécurité 24/7'),
(1, 'Garage'),
(1, 'Groupe électrogène'),

-- Appartement Haie Vive
(2, 'Wifi'),
(2, 'Climatisation'),
(2, 'Meublé'),

-- Maison Porto-Novo
(3, 'Jardin'),
(3, 'Garage'),
(3, 'Sécurité 24/7'),
(3, 'Puits'),

-- Studio Akpakpa
(4, 'Wifi'),
(4, 'Climatisation'),
(4, 'Meublé'),
(4, 'Cuisine moderne'),

-- Villa Parakou (suite)
(5, 'Piscine'),
(5, 'Jardin'),
(5, 'Garage'),
(5, 'Sécurité 24/7'),
(5, 'Climatisation'),
(5, 'Groupe électrogène'),

-- Duplex Godomey
(6, 'Wifi'),
(6, 'Sécurité 24/7'),
(6, 'Balcon'),
(6, 'Parking');

-- Insérer quelques vidéos de test
INSERT INTO property_videos (property_id, video_url, display_order, duration_seconds) VALUES
(1, 'https://assets.mixkit.co/videos/preview/mixkit-living-room-with-a-fireplace-2729-large.mp4', 1, 30),
(3, 'https://assets.mixkit.co/videos/preview/mixkit-living-room-with-a-fireplace-2729-large.mp4', 1, 45),
(5, 'https://assets.mixkit.co/videos/preview/mixkit-living-room-with-a-fireplace-2729-large.mp4', 1, 60);