package com.cricket.Utils;

import com.cricket.repository.entities.Category;

public class Mappers {

    public static Category mapCategory(String category) {
        if (category != null) {
            return switch (category.toUpperCase()) {
                case "BATTING" -> com.cricket.repository.entities.Category.BATTING;
                case "BOWLING" -> com.cricket.repository.entities.Category.BOWLING;
                case "FIELDING" -> com.cricket.repository.entities.Category.FIELDING;
                default -> throw new IllegalArgumentException("Invalid category: " + category);
            };
        }
        return null;
    }
}
