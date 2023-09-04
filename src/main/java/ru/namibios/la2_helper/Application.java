package ru.namibios.la2_helper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Application {
    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {

        logger.info("start application");

        Long time = Config.instance().getTime();

        logger.info("time: {} ms", time);
        new Gui(time);

        logger.info("stop application");

    }
}