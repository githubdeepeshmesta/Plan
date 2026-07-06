-- Users table (for JWT authentication)
CREATE TABLE IF NOT EXISTS users (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    username   VARCHAR(100) NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,
    email      VARCHAR(150) NOT NULL UNIQUE,
    role       VARCHAR(50)  NOT NULL DEFAULT 'ROLE_USER'
);

-- Teacher table
CREATE TABLE IF NOT EXISTS teacher (
    id                   BIGINT AUTO_INCREMENT PRIMARY KEY,
    name                 VARCHAR(150)  NOT NULL,
    address              VARCHAR(255)  NOT NULL,
    professional_subject VARCHAR(150)  NOT NULL,
    subject_details      TEXT
);
