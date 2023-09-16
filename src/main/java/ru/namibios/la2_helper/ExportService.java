package ru.namibios.la2_helper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_helper.dto.FarmSession;
import ru.namibios.la2_helper.dto.Session;
import ru.namibios.la2_helper.objects.Screen;
import ru.namibios.la2_helper.utils.DateUtils;
import ru.namibios.la2_helper.utils.JsonUtils;
import ru.namibios.la2_helper.utils.StringUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ExportService {

    private static final Logger logger = LoggerFactory.getLogger(ExportService.class);

    private List<FarmSession> sessions = new ArrayList<>();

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

    private Session loadSession(String name) {
        try {
            logger.info("load session {}", name);
            return (Session) JsonUtils.read(name, Session.class);
        } catch (IOException e) {
            logger.info("{} is not found. init new session", name);
            return new Session();
        }
    }

    public void saveSession(FarmSession farmSession) {
        try {

            String name = String.format("farm_%s.json", farmSession.getProfile().getPropertyFile().getName());
            logger.info("save session {} : {}", name, farmSession);

            Session session = loadSession(name);

            List<FarmSession> list = session.getSessions();
            list.add(farmSession);

            JsonUtils.toFile(name, session);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}