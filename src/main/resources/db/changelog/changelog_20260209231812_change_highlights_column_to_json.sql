-- Liquibase migration file: changelog_20260209231812_change_highlights_column_to_json.sql
-- Author: Purushottam
-- Write your SQL here, for example:
-- CREATE TABLE users(id BIGINT PRIMARY KEY, name VARCHAR(100));

ALTER TABLE player_career_highlights
    DROP COLUMN highlight,
    ADD COLUMN career_highlights JSONB NOT NULL;