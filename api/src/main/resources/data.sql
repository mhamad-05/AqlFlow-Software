DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id SERIAL PRIMARY KEY,
                       company_name VARCHAR(100) ,
                       industry VARCHAR(50),
                       team_size VARCHAR(20),
                       phone VARCHAR(30),
                       website VARCHAR(100),
                       email VARCHAR(100) UNIQUE ,
                       password VARCHAR(255) ,
                       agreed_terms BOOLEAN DEFAULT FALSE,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);