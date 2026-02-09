-- Liquibase migration file: changelog_20260210011258_modify_table_name_player_achievements_to_milestones.sql
-- Author: Purushottam
-- Rename table player_achievements to player_milestones

ALTER TABLE player_achievements RENAME TO player_milestones;
