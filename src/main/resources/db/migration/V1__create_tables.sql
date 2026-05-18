CREATE TABLE country (
                         id BIGSERIAL PRIMARY KEY,
                         name VARCHAR(255) NOT NULL
);

CREATE TABLE city (
                      id BIGSERIAL PRIMARY KEY,
                      name VARCHAR(255) NOT NULL,
                      population BIGINT,
                      description TEXT,
                      country_id BIGINT,
                      CONSTRAINT fk_country FOREIGN KEY (country_id) REFERENCES country(id)
);