package ru.namibios.la2_farm_statistic;


import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.dto.Profile;

import java.awt.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Data
public class Config {

    private static final Logger logger = LoggerFactory.getLogger(Config.class);

    public String resources = "resources/";

    private Profile profile;

    private Long timer;

    private Integer fullScreenX;
    private Integer fullScreenY;

    private Integer zoneX;
    private Integer zoneY;
    private Integer zoneW;
    private Integer zoneH;

    private static Config instance;

    private Rectangle fullScreen;
    private Rectangle zone;

    private ProfileService profileService = new ProfileService();

    public Config() {

        try {

            profile = profileService.loadActiveProfile();
            logger.info(profile.toString());

            List<String> configFile = Files.readAllLines(Paths.get(System.getProperty("configFile")));

            for (String line : configFile) {
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] split = line.split(":");
                System.setProperty(split[0], split[1].trim());
            }

            timer = Long.valueOf(System.getProperty("timer", "5"));
            logger.info("timer: {} minutes", timer );

            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            int width = (int) screenSize.getWidth();
            int height = (int) screenSize.getHeight();

            fullScreenX = width;
            logger.info("fullscreen_x: {}", width);

            fullScreenY = height;
            logger.info("fullscreen_y: {}", height);

            zoneX = Integer.valueOf(System.getProperty("zone_x"));
            logger.info("zone_x: {}", zoneX);

            zoneY = Integer.valueOf(System.getProperty("zone_y"));
            logger.info("zone_y: {}", zoneY);

            zoneW = Integer.valueOf(System.getProperty("zone_w"));
            logger.info("zone_w: {}", zoneW);

            zoneH = Integer.valueOf(System.getProperty("zone_h"));
            logger.info("zone_h: {}", zoneH);


            fullScreen = new Rectangle(0, 0, fullScreenX, fullScreenY);

            zone = new Rectangle(zoneX, zoneY, zoneW, zoneH);

            Path personFolder = Paths.get(resources, profile.getPropertyFile().getName());
            if (!Files.exists(personFolder)) {
                logger.info("create dir: {}", personFolder);
                Files.createDirectories(personFolder);
            }

        } catch (Exception e) {
            logger.error("", e);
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

}