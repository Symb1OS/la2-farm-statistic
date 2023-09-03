package ru.namibios.la2_helper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Application {
    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {

        logger.info("start application");

        String personName = Config.instance().getPersonName();
        String location = Config.instance().getLocation();
        Long time = Config.instance().getTime();
        Integer startDelay = Config.instance().getStartDelay();

        time = time * 1000 * 60;
        logger.info("time: {} ms", time);

        Runner runner = new Runner(personName, time, startDelay, location);
        runner.run();

        logger.info("stop application");

    }
}