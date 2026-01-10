package com.cricket.commons;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LiquibaseMigrationGenerator {

    private static final String CHANGELOG_FILE = "src/main/resources/db/changelog";

    public static void createMigrationFile(String description,
                                           String author) {

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        String formattedDescription = description.trim().toLowerCase().replaceAll("\\s+", "_");

        String filename = String.format("changelog_%s_%s.sql", timestamp, formattedDescription);

        File folder = new File(CHANGELOG_FILE);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(folder, filename);

        try (FileWriter writer = new FileWriter(file)) {

            writer.write("-- Liquibase migration file: " + filename + "\n");
            writer.write("-- Author: " + author + "\n");
            writer.write("-- Write your SQL here, for example:\n");
            writer.write("-- CREATE TABLE users(id BIGINT PRIMARY KEY, name VARCHAR(100));\n");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java LiquibaseMigrationGenerator <description> <author>");
            return;
        }
        createMigrationFile(args[0], args[1]);
    }
}
