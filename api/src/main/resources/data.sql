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

INSERT INTO projects (project_code, name, owner, category, status, start_date, due_date, description, headline, progress_percent, priority_level, client, budget, hero_image, icon, accent_color)
VALUES
    ('PRJ-001', 'AI Chatbot Platform', 'Amelia Reed', 'Automation', 'IN_PROGRESS', '2024-03-10', '2024-10-12',
     'Unified conversational AI platform connecting support, marketing, and sales workflows.', 'Conversational intelligence for every team.', 68, 1, 'Aqlura CX', 85000.00,
     '/org/example/frontend/images/imageSlide1.png', '🤖', '#6366F1'),
    ('PRJ-002', 'Revenue Intelligence Dashboard', 'Marcus Lee', 'Analytics', 'PLANNING', '2024-05-01', '2024-12-03',
     'Interactive analytics workspace integrating finance KPIs with predictive forecasting.', 'Predictive insights for resilient revenue operations.', 32, 2, 'Northwind Finance', 125000.00,
     '/org/example/frontend/images/imageSlide2.png', '📊', '#0EA5E9'),
    ('PRJ-003', 'PeopleOps Automation Suite', 'Sara Collins', 'HR', 'COMPLETED', '2023-11-02', '2024-08-21',
     'Automated onboarding, learning, and compliance flows tailored to distributed teams.', 'Empower teams with modern people operations.', 100, 2, 'Globex Talent', 64000.00,
     '/org/example/frontend/images/imageSlide3.png', '🧩', '#10B981'),
    ('PRJ-004', 'Procurement Modernization', 'David Nwosu', 'Operations', 'IN_PROGRESS', '2024-02-01', '2024-11-08',
     'Digitized vendor evaluation, contract workflows, and AI-assisted spend controls.', 'Reinvent procurement for resilient supply chains.', 54, 3, 'Aqlura Ops', 99000.00,
     '/org/example/frontend/images/imageSlide2.png', '🛠', '#F59E0B'),
    ('PRJ-005', 'Sustainability Insights Hub', 'Talia Gomez', 'ESG', 'ON_HOLD', '2024-04-01', '2025-01-15',
     'Consolidated ESG reporting hub with automated carbon intelligence and supplier scoring.', 'Operationalize ESG data across the enterprise.', 18, 1, 'Evergreen Partners', 132000.00,
     '/org/example/frontend/images/imageSlide1.png', '🌿', '#22D3EE');

INSERT INTO project_tags (project_id, tag) VALUES
    (1, 'AI'),
    (1, 'Customer Success'),
    (1, 'Automation'),
    (2, 'Finance'),
    (2, 'Analytics'),
    (2, 'Dashboard'),
    (3, 'HR'),
    (3, 'Automation'),
    (3, 'Compliance'),
    (4, 'Operations'),
    (4, 'Vendors'),
    (4, 'AI'),
    (5, 'ESG'),
    (5, 'Sustainability'),
    (5, 'Reporting');
