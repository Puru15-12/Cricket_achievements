package com.cricket.Utils;

import com.cricket.repository.entities.Category;
import com.cricket.repository.entities.FormatType;

public class Mappers {

    public static Category mapCategory(String category) {
        if (category != null) {
            return switch (category.toUpperCase()) {
                case "BATTING" -> Category.BATTING;
                case "BOWLING" -> Category.BOWLING;
                case "FIELDING" -> Category.FIELDING;
                default -> throw new IllegalArgumentException("Invalid category: " + category);
            };
        }
        return null;
    }

    public static FormatType mapFormat(String format) {
        if (format != null) {
            return switch (format.toUpperCase()) {
                case "ODI" -> FormatType.ODI;
                case "T20I" -> FormatType.T20I;
                case "TEST" -> FormatType.TEST;
                case "IPL" -> FormatType.IPL;
                default -> throw new IllegalArgumentException("Invalid format: " + format);
            };
        }
        return null;
    }
}
