package ru.namibios.la2_farm_statistic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Application {

    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {

        logger.info("start application");

        if (args.length != 1) {
            throw new RuntimeException("config file is expected on args");
        }

        String configFile = args[0];

        System.setProperty("configFile", configFile);

        Manager manager = new Manager();
        manager.initGui();

    }
}