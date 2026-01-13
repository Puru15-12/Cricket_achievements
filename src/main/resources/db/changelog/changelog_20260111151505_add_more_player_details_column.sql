-- Liquibase migration file: changelog_20260111151505_add_more_player_details_column.sql
-- Author: Purushottam
-- Write your SQL here, for example:
-- CREATE TABLE users(id BIGINT PRIMARY KEY, name VARCHAR(100));

ALTER TABLE players
ADD COLUMN full_name VARCHAR(100),
ADD COLUMN nickname VARCHAR(50),
ADD COLUMN date_of_birth DATE,
ADD COLUMN birth_place VARCHAR(100),
ADD COLUMN jersey_number INT,
ADD COLUMN height_cm SMALLINT,
ADD COLUMN image_url VARCHAR(255),
ADD COLUMN country_flag VARCHAR(10);
