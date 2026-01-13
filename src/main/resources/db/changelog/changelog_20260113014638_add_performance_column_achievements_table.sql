-- Liquibase migration file: changelog_20260113014638_add_performance_column_achievements_table.sql
-- Author: Purushottam
-- Write your SQL here, for example:
-- CREATE TABLE users(id BIGINT PRIMARY KEY, name VARCHAR(100));

ALTER TABLE achievements
ADD COLUMN performance JSONB;

