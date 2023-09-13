package ru.namibios.la2_helper;


import lombok.Data;
import lombok.ToString;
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

    @Data
    @ToString
    public static class Profile {
        private String profileName;
        private String profession;
        private Integer lvl;
        private Integer pAtk;
        private Integer mAtk;
        private Integer pDef;
        private Integer mDef;
    }

    public Config() {

        try {

            profile = new Profile();

            profile.setProfileName(System.getProperty("profile"));

            List<String> configFile = Files.readAllLines(Paths.get(System.getProperty("configFile")));
            configFile.addAll(Files.readAllLines(Paths.get(profile.getProfileName())));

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

            profile.setProfession(System.getProperty("class", "unknown"));
            profile.setLvl(Integer.valueOf(System.getProperty("lvl", "0")));
            profile.setPAtk(Integer.valueOf(System.getProperty("p_atk", "0")));
            profile.setMAtk(Integer.valueOf(System.getProperty("m_atk", "0")));
            profile.setPDef(Integer.valueOf(System.getProperty("p_def", "0")));
            profile.setMDef(Integer.valueOf(System.getProperty("m_def", "0")));

            logger.info(profile.toString());

            fullScreen = new Rectangle(0, 0, fullScreenX, fullScreenY);

            zone = new Rectangle(zoneX, zoneY, zoneW, zoneH);

            Path personFolder = Paths.get(resources, profile.getProfileName());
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