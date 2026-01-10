-- Liquibase migration file: changelog_20251009165145_create_players_table.sql
-- Author: purushottam
-- Write your SQL here, for example:
-- CREATE TABLE users(id BIGINT PRIMARY KEY, name VARCHAR(100));

CREATE TABLE IF NOT EXISTS players (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    country VARCHAR(100),
    batting_style VARCHAR(100),
    bowling_style VARCHAR(100),
    team VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

