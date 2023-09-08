package ru.namibios.la2_helper;

public final class Utils {

    private Utils() {}

    public static final String replaceSpace(String str) {
        return str.replaceAll(" ", "_");
    }
}