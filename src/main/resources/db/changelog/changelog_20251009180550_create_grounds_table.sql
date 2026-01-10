-- Liquibase migration file: changelog_20251009180550_create_grounds_table.sql
-- Author: purushottam
-- Write your SQL here, for example:
-- CREATE TABLE users(id BIGINT PRIMARY KEY, name VARCHAR(100));

CREATE TABLE grounds (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    city VARCHAR(100),
    country VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
