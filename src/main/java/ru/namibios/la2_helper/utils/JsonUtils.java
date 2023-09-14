package ru.namibios.la2_helper.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonUtils {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static void toFile(Object o) throws IOException {
        mapper.writeValue(new File("test.json"), o);
    }

    public Object read(String file, Class clazz) throws JsonProcessingException {
        return mapper.readValue(file, clazz);
    }

}
