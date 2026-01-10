-- Liquibase migration file: changelog_20251021174239_change_id_from_uuid_to_varchar.sql
-- Author: purushottam
-- Write your SQL here, for example:
-- CREATE TABLE users(id BIGINT PRIMARY KEY, name VARCHAR(100));


-- Drop foreign key constraints first
  ALTER TABLE achievements DROP CONSTRAINT IF EXISTS fk_player;
  ALTER TABLE achievements DROP CONSTRAINT IF EXISTS fk_ground;

  -- Change players table
  ALTER TABLE players ALTER COLUMN id TYPE VARCHAR(26);

  -- Change grounds table
  ALTER TABLE grounds ALTER COLUMN id TYPE VARCHAR(26);

  -- Change achievements table
  ALTER TABLE achievements ALTER COLUMN id TYPE VARCHAR(26);
  ALTER TABLE achievements ALTER COLUMN player_id TYPE VARCHAR(26);
  ALTER TABLE achievements ALTER COLUMN ground_id TYPE VARCHAR(26);

  -- Recreate foreign key constraints
  ALTER TABLE achievements
      ADD CONSTRAINT fk_player FOREIGN KEY (player_id) REFERENCES players(id);

  ALTER TABLE achievements
      ADD CONSTRAINT fk_ground FOREIGN KEY (ground_id) REFERENCES grounds(id);
