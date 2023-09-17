package ru.namibios.la2_farm_statistic.utils;

public final class StringUtils {

    private StringUtils() {}

    public static String replaceSpace(String str) {
        return str.replaceAll(" ", "_");
    }

    public static Long defLongIfEmpty(String value, String def) {
        if (value.trim().isEmpty()) {
            return Long.parseLong(def);
        }
        return Long.parseLong(value);
    }

    public static String defIfEmpty(String value, String def) {
        if (value.trim().isEmpty()) {
            return def;
        }
        return value;
    }
}