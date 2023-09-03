package ru.namibios.la2_helper;


import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;

@Data
public class Config {
    private static final Logger logger = LoggerFactory.getLogger(Config.class);

    public String resources = "resources/";

    private String personName;
    private String location;
    private Long time;

    private Integer fullScreenX;
    private Integer fullScreenY;

    private Integer zoneX;
    private Integer zoneY;
    private Integer zoneW;
    private Integer zoneH;

    private Integer startDelay = 0;
    private Integer printTimer = 0;

    private static Config instance;

    private Rectangle fullScreen;
    private Rectangle zone;

    public Config() {

        try {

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

            fullScreen = new Rectangle(0, 0, fullScreenX, fullScreenY);

            zone = new Rectangle(zoneX, zoneY, zoneW, zoneH);

        } catch (Exception e) {
            throw new RuntimeException();
        }

    }

    public static Config instance() {
        if (instance != null) {
            return instance;
        } else {
            instance = new Config();
        }
        return instance;
    }

    private void checkProperty() throws IOException {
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

        Path personFolder = Paths.get(resources, personName);
        if (!Files.exists(personFolder)) {
            logger.info("create dir: {}", personFolder);
            Files.createDirectories(personFolder);
        }
    }

}