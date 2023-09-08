package ru.namibios.la2_helper;


import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Data
public class Config {

    private static final Logger logger = LoggerFactory.getLogger(Config.class);

    public String resources = "resources/";

    private String profile;
    private String profession;
    private Integer lvl;
    private Integer pAtk;
    private Integer mAtk;
    private Integer pDef;
    private Integer mDef;

    private Integer fullScreenX;
    private Integer fullScreenY;

    private Integer zoneX;
    private Integer zoneY;
    private Integer zoneW;
    private Integer zoneH;

    private static Config instance;

    private Rectangle fullScreen;
    private Rectangle zone;

    public Config() {

        try {

            profile = System.getProperty("profile");

            List<String> configFile = Files.readAllLines(Paths.get(System.getProperty("configFile")));
            configFile.addAll(Files.readAllLines(Paths.get(profile)));

            for (String line : configFile) {
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] split = line.split(":");
                System.setProperty(split[0], split[1].trim());
            }

            fullScreenX = Integer.valueOf(System.getProperty("fullscreen_x"));
            logger.info("fullscreen_x: {}", fullScreenX);

            fullScreenY = Integer.valueOf(System.getProperty("fullscreen_y"));
            logger.info("fullscreen_y: {}", fullScreenY);

            zoneX = Integer.valueOf(System.getProperty("zone_x"));
            logger.info("zone_x: {}", zoneX);

            zoneY = Integer.valueOf(System.getProperty("zone_y"));
            logger.info("zone_y: {}", zoneY);

            zoneW = Integer.valueOf(System.getProperty("zone_w"));
            logger.info("zone_w: {}", zoneW);

            zoneH = Integer.valueOf(System.getProperty("zone_h"));
            logger.info("zone_h: {}", zoneH);

            profession = System.getProperty("class", "unknown");
            logger.info("profession: {}", profession);

            lvl = Integer.valueOf(System.getProperty("lvl", "0"));

            pAtk = Integer.valueOf(System.getProperty("p_atk", "0"));
            mAtk = Integer.valueOf(System.getProperty("m_atk", "0"));
            pDef = Integer.valueOf(System.getProperty("p_def", "0"));
            mDef = Integer.valueOf(System.getProperty("m_def", "0"));

            fullScreen = new Rectangle(0, 0, fullScreenX, fullScreenY);

            zone = new Rectangle(zoneX, zoneY, zoneW, zoneH);

            Path personFolder = Paths.get(resources, profile);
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