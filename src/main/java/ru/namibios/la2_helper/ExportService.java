package ru.namibios.la2_helper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_helper.dto.FarmSession;
import ru.namibios.la2_helper.objects.Screen;
import ru.namibios.la2_helper.utils.DateUtils;
import ru.namibios.la2_helper.utils.JsonUtils;
import ru.namibios.la2_helper.utils.StringUtils;

import java.io.IOException;

public class ExportService {

    private static final Logger logger = LoggerFactory.getLogger(ExportService.class);

    private void saveScreen(Screen screen, String name) {
        try {

            screen.saveImage(Config.instance().getProfile().getPropertyFile().getName(), name);

        } catch (Exception e) {
            logger.error("", e);
        }
    }

    public void saveLoot(Screen screen, String location, Long expValue, Long adenaValue, Long lCoinValue) {
        try {

            String format = "adena_%s__exp_%s__lcoin_%s__%s__%s__%s.jpg";
            String name = String.format(format, adenaValue, expValue, lCoinValue, StringUtils.replaceSpace(location), 5, DateUtils.getYYYY_MM_DD_HH_MM_SS());

            saveScreen(screen, name);

        } catch (Exception e) {
            logger.error("", e);
        }
    }

    public void saveSession(FarmSession farmSession) {
        try {

            String profileName = farmSession.getProfile().getPropertyFile().getName();
            JsonUtils.toFile(String.format("farm_%s_%s.json", profileName, DateUtils.getYYYY_MM_DD_HH_MM_SS()), farmSession);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
