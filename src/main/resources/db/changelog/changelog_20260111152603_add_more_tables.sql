-- Liquibase migration file: changelog_20260111152603_add_more_tables.sql
-- Author: Purushottam
-- Write your SQL here, for example:
-- CREATE TABLE users(id BIGINT PRIMARY KEY, name VARCHAR(100));

CREATE TABLE player_biodata (
    player_id VARCHAR(26) PRIMARY KEY,
    biography TEXT NOT NULL,

    FOREIGN KEY (player_id) REFERENCES players(id)
);

CREATE TABLE player_achievements (
    id VARCHAR(26) PRIMARY KEY,
    player_id VARCHAR(26) NOT NULL,

    title VARCHAR(150) NOT NULL,
    year VARCHAR(20),
    description TEXT,

    FOREIGN KEY (player_id) REFERENCES players(id)
);

CREATE TABLE player_career_highlights (
    id VARCHAR(26) PRIMARY KEY,
    player_id VARCHAR(26) NOT NULL,

    highlight TEXT NOT NULL,

    FOREIGN KEY (player_id) REFERENCES players(id)
);

CREATE TABLE player_social_media (
    id VARCHAR(26) PRIMARY KEY,
    player_id VARCHAR(26) NOT NULL,

    platform VARCHAR(30) NOT NULL,     -- instagram, twitter, facebook
    url VARCHAR(255) NOT NULL,
    username VARCHAR(100),
    followers BIGINT,

    FOREIGN KEY (player_id) REFERENCES players(id),
    UNIQUE (player_id, platform)
);

CREATE TABLE formats (
    id VARCHAR(26) PRIMARY KEY,
    name VARCHAR(20) UNIQUE NOT NULL
);

CREATE TABLE player_format_stats (
    id VARCHAR(26) PRIMARY KEY,

    player_id VARCHAR(26) NOT NULL,
    format_id VARCHAR(26) NOT NULL,

    -- Career stats
    matches INT,
    innings INT,
    runs INT,
    highest_score VARCHAR(10),
    average DECIMAL(5,2),
    strike_rate DECIMAL(6,2),
    hundreds INT,
    fifties INT,
    wickets INT,
    best_bowling VARCHAR(10),

    -- Debut info
    debut_date DATE,
    debut_against VARCHAR(100),
    debut_venue VARCHAR(150),

    FOREIGN KEY (player_id) REFERENCES players(id),
    FOREIGN KEY (format_id) REFERENCES formats(id),

    UNIQUE (player_id, format_id)
);


