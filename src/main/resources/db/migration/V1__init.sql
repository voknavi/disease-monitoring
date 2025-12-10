CREATE TABLE region (
                        code VARCHAR(10) PRIMARY KEY,
                        name VARCHAR(100) NOT NULL
);

CREATE TABLE country (
                         code VARCHAR(10) PRIMARY KEY,
                         name VARCHAR(100) NOT NULL,
                         region_code VARCHAR(10) REFERENCES region(code),
                         is_locked BOOLEAN DEFAULT FALSE
);

CREATE TABLE indicator (
                           code VARCHAR(50) PRIMARY KEY,
                           name VARCHAR(255) NOT NULL,
                           is_locked BOOLEAN DEFAULT FALSE
);

CREATE TABLE disease (
                         id BIGINT PRIMARY KEY,
                         indicator_code VARCHAR(50) NOT NULL REFERENCES indicator(code),
                         country_code VARCHAR(10) REFERENCES country(code),
                         region_code VARCHAR(10) REFERENCES region(code),
                         time_dim_type VARCHAR(10) NOT NULL,
                         time_dim INT NOT NULL,
                         numeric_value BIGINT,
                         record_date TIMESTAMP,
                         time_begin TIMESTAMP,
                         time_end TIMESTAMP
);

CREATE TABLE role (
                      id INT PRIMARY KEY,
                      name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE users (
                       id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                       username VARCHAR(100) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       role_id INT NOT NULL REFERENCES role(id)
);
