-- Liquibase migration file: changelog_20260209183816_delete_format_table_and_edit_mappings.sql
-- Author: Purushottam
-- Drop formats table and modify player_format_stats to use string enum instead of foreign key

-- Step 1: Drop the foreign key constraint on format_id (PostgreSQL auto-generates name)
ALTER TABLE player_format_stats 
    DROP CONSTRAINT IF EXISTS player_format_stats_format_id_fkey;

-- Step 2: Drop the unique constraint that includes format_id (PostgreSQL auto-generates name)
ALTER TABLE player_format_stats 
    DROP CONSTRAINT IF EXISTS player_format_stats_player_id_format_id_key;

-- Step 3: Drop the format_id column and add format column as VARCHAR for enum values
ALTER TABLE player_format_stats 
    DROP COLUMN format_id,
    ADD COLUMN format VARCHAR(20) NOT NULL;

-- Step 4: Recreate unique constraint with new format column
ALTER TABLE player_format_stats 
    ADD CONSTRAINT player_format_stats_player_id_format_key UNIQUE (player_id, format);

-- Step 5: Drop the formats table
DROP TABLE IF EXISTS formats;

