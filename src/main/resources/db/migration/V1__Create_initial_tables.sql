-- Création table users
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    phone VARCHAR(20) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('TENANT', 'OWNER') NOT NULL,
    city VARCHAR(50),
    avatar_url VARCHAR(500),
    is_verified BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Création table properties
CREATE TABLE properties (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    owner_id BIGINT NOT NULL,
    title VARCHAR(200) NOT NULL,
    price DECIMAL(12,2) NOT NULL CHECK (price > 0),
    city VARCHAR(50) NOT NULL,
    district VARCHAR(100) NOT NULL,
    bedrooms INT DEFAULT 0 CHECK (bedrooms >= 0),
    living_rooms INT DEFAULT 0 CHECK (living_rooms >= 0),
    showers INT DEFAULT 0 CHECK (showers >= 0),
    description TEXT,
    deposit_months INT DEFAULT 0 CHECK (deposit_months >= 0),
    advance_months INT DEFAULT 0 CHECK (advance_months >= 0),
    is_available BOOLEAN DEFAULT TRUE,
    views INT DEFAULT 0 CHECK (views >= 0),
    saves INT DEFAULT 0 CHECK (saves >= 0),
    published_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (owner_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tables pour les collections
CREATE TABLE property_images (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    property_id BIGINT NOT NULL,
    image_url VARCHAR(500) NOT NULL,
    display_order INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (property_id) REFERENCES properties(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE property_videos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    property_id BIGINT NOT NULL,
    video_url VARCHAR(500) NOT NULL,
    display_order INT DEFAULT 0,
    duration_seconds INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (property_id) REFERENCES properties(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE property_amenities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    property_id BIGINT NOT NULL,
    amenity VARCHAR(100) NOT NULL,
    
    FOREIGN KEY (property_id) REFERENCES properties(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Index pour les performances
CREATE INDEX idx_users_phone ON users(phone);
CREATE INDEX idx_users_role ON users(role);
CREATE INDEX idx_users_created_at ON users(created_at);

CREATE INDEX idx_properties_city ON properties(city);
CREATE INDEX idx_properties_available ON properties(is_available);
CREATE INDEX idx_properties_owner ON properties(owner_id);
CREATE INDEX idx_properties_published_at ON properties(published_at DESC);
CREATE INDEX idx_properties_price ON properties(price);
CREATE INDEX idx_properties_city_available ON properties(city, is_available);

CREATE INDEX idx_property_images_property ON property_images(property_id);
CREATE INDEX idx_property_videos_property ON property_videos(property_id);
CREATE INDEX idx_property_amenities_property ON property_amenities(property_id);