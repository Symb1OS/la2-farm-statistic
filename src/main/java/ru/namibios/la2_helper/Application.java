package ru.namibios.la2_helper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;

public class Application {
    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    public static final String RESOURCES = "resources/";

    private static String personName = null;
    private static String location = null;
    private static Long time = null;

    private static Integer fullScreenX = null;
    private static Integer fullScreenY = null;

    private static Integer zoneX = null;
    private static Integer zoneY = null;
    private static Integer zoneW = null;
    private static Integer zoneH = null;

    private static Integer startDelay = 0;
    private static Integer printTimer = 0;

    private static void property() throws IOException {
        List<String> configFile = Files.readAllLines(Paths.get("config"));

        for (String line : configFile) {
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }

            String[] split = line.split(":");

            String property = split[0];
            String value = split[1];

            if (property.equals("name")) {
                personName = value;
                logger.info("personName: {}", personName);
            }
            if (property.equals("time")) {
                time = Long.parseLong(value);
                logger.info("time: {}", time);
            }

            if (property.equals("location")) {
                location = value;
                logger.info("location: {}", location);
            }

            if (property.equals("fullscreen_x")) {
                fullScreenX = Integer.parseInt(value);
                logger.info("fullscreen_x: {}", fullScreenX);
            }

            if (property.equals("fullscreen_y")) {
                fullScreenY = Integer.parseInt(value);
                logger.info("fullscreen_y: {}", fullScreenY);
            }

            if (property.equals("zone_x")) {
                zoneX = Integer.parseInt(value);
                logger.info("zone_x: {}", zoneX);
            }

            if (property.equals("zone_y")) {
                zoneY = Integer.parseInt(value);
                logger.info("zone_y: {}", zoneY);
            }

            if (property.equals("zone_w")) {
                zoneW = Integer.parseInt(value);
                logger.info("zone_w: {}", zoneW);
            }

            if (property.equals("zone_h")) {
                zoneH = Integer.parseInt(value);
                logger.info("zone_h: {}", zoneH);
            }

            if (property.equals("start_delay")) {
                startDelay = Integer.parseInt(value);
                logger.info("start_delay: {}", startDelay);
            }

            if (property.equals("print_timer")) {
                printTimer = Integer.parseInt(value);
                logger.info("print_timer: {}", printTimer);
            }

        }

        checkProperty();

        FULL_SCREEN = new Rectangle(0, 0, fullScreenX, fullScreenY);

        ZONE = new Rectangle(zoneX, zoneY, zoneW, zoneH);

    }

    private static void checkProperty() throws IOException {
        if (personName == null) {
            logger.error("person name must not be null");
            System.exit(1);
        }

        if (time == null) {
            logger.error("time must not be null");
            System.exit(1);
        }

        if (location == null) {
            logger.error("location must not be null");
            System.exit(1);
        }

        if (Objects.isNull(fullScreenX) || Objects.isNull(fullScreenY) ) {
            logger.error("fullScreen must not be null");
            System.exit(1);
        }

        if (Objects.isNull(zoneX) || Objects.isNull(zoneY) || Objects.isNull(zoneW) || Objects.isNull(zoneH) ) {
            logger.error("zone must not be null");
            System.exit(1);
        }

        Path personFolder = Paths.get(RESOURCES, personName);
        if (!Files.exists(personFolder)) {
            logger.info("create dir: {}", personFolder);
            Files.createDirectories(personFolder);
        }
    }

    private static void screen(Rectangle zone) throws AWTException {
        Screen screen = new Screen(zone, false);
        screen.saveImage(personName, time, location, "f");
    }

    private static void screen(Rectangle zone, Rectangle sub) throws AWTException {
        Screen screen = new Screen(zone, false);
        screen.toZone(sub);
        screen.saveImage(personName, time, location, "z");
    }

    private static Rectangle FULL_SCREEN;
    private static Rectangle ZONE = new Rectangle(0, 0, 100, 100);

    private static void timer() throws InterruptedException {
        logger.info("start timer");

        long start = System.currentTimeMillis();
        while (true) {
            long current = System.currentTimeMillis();
            long dif = current - start;
            if ((int) dif % 5000 == 0) {
                logger.info("{} seconds", ((time - dif) / 1000));
                Thread.sleep(1000);
            }
            if (dif >= time)
                break;
        }
        logger.info("stop timer");
    }

    public static void main(String[] args) throws IOException, AWTException, InterruptedException {

        logger.info("start application");

        property();

        checkProperty();

        time = time * 1000 * 60;
        logger.info("time: {} ms", time);

        logger.info("wait {} ms..", startDelay);
        Thread.sleep(startDelay);

        timer();

        screen(FULL_SCREEN);
        screen(FULL_SCREEN, ZONE);

        logger.info("stop application");

    }
}