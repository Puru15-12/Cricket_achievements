-- Liquibase migration file: changelog_20251009181256_create_achievements_table.sql
-- Author: purushottam
-- Write your SQL here, for example:
-- CREATE TABLE users(id BIGINT PRIMARY KEY, name VARCHAR(100));

CREATE TABLE achievements (
    id UUID PRIMARY KEY,
    player_id UUID NOT NULL,
    ground_id UUID NOT NULL,
    category VARCHAR(50) NOT NULL,
    achievement_type VARCHAR(100) NOT NULL,
    description TEXT NOT NULL,
    achievement_date DATE,
    opponent_country VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_player FOREIGN KEY (player_id) REFERENCES players(id) ON DELETE CASCADE,
    CONSTRAINT fk_ground FOREIGN KEY (ground_id) REFERENCES grounds(id) ON DELETE CASCADE
);
