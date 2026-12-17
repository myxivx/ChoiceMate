package com.choicemate.util;

public class ValidationUtil {

    private static final int MAX_INPUT_LENGTH = 500;

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean isTooLong(String str) {
        return str != null && str.length() > MAX_INPUT_LENGTH;
    }

    public static String sanitize(String input) {
        if (input == null) return "";
        return input
                .replace("&",  "&amp;")
                .replace("<",  "&lt;")
                .replace(">",  "&gt;")
                .replace("\"", "&quot;")
                .replace("'",  "&#x27;")
                .trim();
    }

    public static boolean isValidLatitude(double lat) {
        return lat >= -90.0 && lat <= 90.0;
    }

    public static boolean isValidLongitude(double lon) {
        return lon >= -180.0 && lon <= 180.0;
    }

    public static String validateRequired(String value, String fieldName) {
        if (isNullOrEmpty(value)) {
            throw new IllegalArgumentException(fieldName + " 값이 필요합니다.");
        }
        if (isTooLong(value)) {
            throw new IllegalArgumentException(fieldName + " 값이 너무 깁니다. (최대 500자)");
        }
        return sanitize(value);
    }
}
