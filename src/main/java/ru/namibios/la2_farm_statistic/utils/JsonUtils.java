package ru.namibios.la2_farm_statistic.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonUtils {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static void toFile(String file, Object o) throws IOException {
        mapper.writeValue(new File(file), o);
    }

    public static Object read(String file, Class<?> clazz) throws IOException {
        return mapper.readValue(new File(file), clazz);
    }

}
