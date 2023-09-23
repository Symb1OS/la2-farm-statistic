package ru.namibios.la2_farm_statistic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Application {

    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {

        logger.info("start application");

        Manager manager = new Manager();
        manager.initGui();

    }
}