package ru.namibios.la2_farm_statistic;


import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.dto.ConfigFile;
import ru.namibios.la2_farm_statistic.dto.Profile;
import ru.namibios.la2_farm_statistic.utils.JsonUtils;

import java.awt.*;
import java.io.IOException;

@Data
public class Config {

    private static final Logger logger = LoggerFactory.getLogger(Config.class);

    private ConfigFile configFile;

    private Profile profile;

    private Rectangle fullScreen;
    private Rectangle zone;

    private ProfileService profileService = new ProfileService();

    private static Config instance;

    public static Config instance() {
        if (instance != null) {
            return instance;
        } else {
            instance = new Config();
        }
        return instance;
    }

    public void saveConfigFile() {
        try {
            logger.info("Update config");
            JsonUtils.toFile(PathLoader.config().toString(), configFile);
        } catch (Exception e) {
            logger.info("", e);
        }
    }

    private ConfigFile defaultConfigFile() {
        ConfigFile configFile = new ConfigFile();
        configFile.setTimer(5L);

        configFile.setZoneX(0);
        configFile.setZoneY(850);
        configFile.setZoneW(1000);
        configFile.setZoneH(590);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) screenSize.getWidth();
        int height = (int) screenSize.getHeight();

        configFile.setFullScreenX(width);
        configFile.setFullScreenY(height);

        return configFile;
    }

    public Config() {

        try {

            profile = profileService.loadActiveProfile();
            logger.info(profile.toString());

        } catch (IOException ioException) {
            logger.error("", ioException);
            throw new RuntimeException();
        }

        try {

            logger.info("Load config file: {}", PathLoader.config().toFile());
            configFile = (ConfigFile) JsonUtils.read(PathLoader.config().toString(), ConfigFile.class);

        } catch (Exception e) {
            logger.info("Create new default config");
            configFile = defaultConfigFile();
            try {
                JsonUtils.toFile(PathLoader.config().toString(), configFile);
            } catch (Exception ee) {
                logger.error("", ee);
                throw new RuntimeException();
            }
        }

        fullScreen = new Rectangle(0, 0, configFile.getFullScreenX(), configFile.getFullScreenY());
        zone = new Rectangle(configFile.getZoneX(), configFile.getZoneY(), configFile.getZoneW(), configFile.getZoneH());
    }

}