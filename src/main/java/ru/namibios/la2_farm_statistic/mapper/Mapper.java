package ru.namibios.la2_farm_statistic.mapper;

import javax.swing.*;

public class Mapper {

    protected Integer intValue(JTextField field) {
        if (field != null) {
            String text = field.getText();
            return !text.isEmpty() ? Integer.parseInt(field.getText()) : 0;
        }
        return null;
    }

}