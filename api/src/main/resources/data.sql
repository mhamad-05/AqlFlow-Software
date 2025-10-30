DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id SERIAL PRIMARY KEY,
                       user_id VARCHAR(100) UNIQUE,                -- matches userId
                       company_name VARCHAR(100),                 -- matches companyName
                       company_size_choice INT,                   -- matches companySizeChoice
                       industry VARCHAR(100),                     -- matches industry
                       email VARCHAR(100) UNIQUE,                 -- matches email
                       password VARCHAR(255),                     -- matches password
                       website VARCHAR(150),                      -- matches website
                       role VARCHAR(50),                          -- matches role
                       department VARCHAR(100),                   -- matches department
                       phone VARCHAR(30),                         -- matches phone
                       avatar_url TEXT,                           -- matches avatarUrl
                       is_verified BOOLEAN DEFAULT FALSE,         -- matches isVerified
                       joined_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,  -- matches joinedAt
                       last_login_at TIMESTAMP,                   -- matches lastLoginAt
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
