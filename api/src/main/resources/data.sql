DROP TABLE IF EXISTS project_tags;
DROP TABLE IF EXISTS projects;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id SERIAL PRIMARY KEY,
                       user_id VARCHAR(100) UNIQUE,
                       company_name VARCHAR(100),
                       company_size_choice INT,
                       industry VARCHAR(100),
                       email VARCHAR(100) UNIQUE,
                       password VARCHAR(255),
                       website VARCHAR(150),
                       role VARCHAR(50),
                       department VARCHAR(100),
                       phone VARCHAR(30),
                       avatar_url TEXT,
                       is_verified BOOLEAN DEFAULT FALSE,
                       joined_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       last_login_at TIMESTAMP,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE projects (
                          id SERIAL PRIMARY KEY,
                          project_code VARCHAR(50) UNIQUE NOT NULL,
                          name VARCHAR(150) NOT NULL,
                          owner VARCHAR(120) NOT NULL,
                          category VARCHAR(80),
                          status VARCHAR(32) NOT NULL,
                          start_date DATE,
                          due_date DATE,
                          description TEXT,
                          headline VARCHAR(250),
                          progress_percent INT,
                          priority_level INT,
                          client VARCHAR(120),
                          budget NUMERIC(12,2),
                          hero_image VARCHAR(255),
                          icon VARCHAR(16),
                          accent_color VARCHAR(16),
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE project_tags (
                              project_id BIGINT REFERENCES projects(id) ON DELETE CASCADE,
                              tag VARCHAR(40)
);

