CREATE TABLE IF NOT EXISTS persons
(
    id      BIGSERIAL PRIMARY KEY,
    name    VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    age     INTEGER      NOT NULL CHECK (age >= 0),
    city    VARCHAR(100) NOT NULL
);

