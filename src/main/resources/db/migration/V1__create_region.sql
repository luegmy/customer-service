CREATE TABLE IF NOT EXISTS region (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL
);

INSERT INTO region (name) VALUES
('Norteamérica'),
('Latinoamérica'),
('Europa'),
('Asia'),
('África'),
('Oceanía');
