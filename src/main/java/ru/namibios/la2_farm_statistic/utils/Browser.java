package ru.namibios.la2_farm_statistic.utils;

import java.awt.*;
import java.net.URL;

public final class Browser {
    private Browser(){}

    public static void openWebpage(String urlString) {
        try {
            Desktop.getDesktop().browse(new URL(urlString).toURI());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}