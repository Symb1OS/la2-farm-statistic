package ru.namibios.la2_helper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Application {

    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {

        logger.info("start application");

        if (args.length != 2) {
            throw new RuntimeException("config file is expected on args");
        }

        String configFile = args[0];
        String profileName = args[1];

        System.setProperty("configFile", configFile);
        System.setProperty("profile", profileName);

        Manager manager = new Manager();
        manager.initGui();

        logger.info("stop application");

    }
}