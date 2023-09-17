package ru.namibios.la2_helper;

import ru.namibios.la2_helper.dto.Loot;

import java.util.List;

abstract public class CsvExporter<V> {

    protected static final String DELIMETER = ";";
    protected static final String LINE = "\n";

    abstract public String[] headers();

    abstract public String map(V item);

    public String export(List<V> list) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < headers().length; i++) {
            sb.append(headers()[i]);
            if (i != headers().length - 1) {
                sb.append(DELIMETER);
            }
        }

        sb.append(LINE);

        for (V v : list) {
            sb.append(map(v));
        }

        return sb.toString();
    }
}
