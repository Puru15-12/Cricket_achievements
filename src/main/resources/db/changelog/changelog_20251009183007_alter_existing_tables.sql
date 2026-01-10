-- Liquibase migration file: changelog_20251009183007_alter_existing_tables.sql
-- Author: purushottam
-- Write your SQL here, for example:
-- CREATE TABLE users(id BIGINT PRIMARY KEY, name VARCHAR(100));


-- Add column
ALTER TABLE players ADD COLUMN updated_at TIMESTAMP;
ALTER TABLE grounds ADD COLUMN updated_at TIMESTAMP;
ALTER TABLE achievements ADD COLUMN updated_at TIMESTAMP;

-- Initialize with created_at
UPDATE players SET updated_at = created_at;
UPDATE grounds SET updated_at = created_at;
UPDATE achievements SET updated_at = created_at;

