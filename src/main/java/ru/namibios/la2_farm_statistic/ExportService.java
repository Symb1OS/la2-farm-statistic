package ru.namibios.la2_farm_statistic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.dto.FarmSession;
import ru.namibios.la2_farm_statistic.dto.Loot;
import ru.namibios.la2_farm_statistic.dto.Session;
import ru.namibios.la2_farm_statistic.objects.Screen;
import ru.namibios.la2_farm_statistic.utils.DateUtils;
import ru.namibios.la2_farm_statistic.utils.JsonUtils;
import ru.namibios.la2_farm_statistic.utils.StringUtils;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class ExportService {

    private static final Logger logger = LoggerFactory.getLogger(ExportService.class);

    private void saveScreen(Screen screen, String name) {
        try {

            String folder = Config.instance().getProfile().getPropertyFile().getName();
            String filename = Paths.get(Config.instance().getResources(), folder, name).toString();

            File file = new File(filename);
            if (file.mkdirs()) {
                ImageIO.write(screen.getScreenShot(), "jpg", file);
            }
        } catch (Exception e) {
            logger.error("", e);
        }
    }

    public void saveLoot(Screen screen, String location) {
        try {

            String format = "%s__%s__%s.jpg";
            String name = String.format(format, StringUtils.replaceSpace(location), Config.instance().getTimer(), DateUtils.getYYYY_MM_DD_HH_MM_SS());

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

    public void saveCsv() {

        try {

            String profileName = Config.instance().getProfile().getPropertyFile().getName();
            String json = String.format("farm_%s.json", profileName);
            String csv = String.format("farm_%s.csv", profileName);

            logger.info("export {} to {}", json, csv);

            Session session = loadSession(json);
            List<Loot> loots = session.getSessions().stream()
                    .map(FarmSession::getLoot)
                    .collect(Collectors.toList());

            LootExporter lootExporter = new LootExporter();
            String export = lootExporter.export(loots);

            Files.writeString(Paths.get(csv), export);

        } catch (IOException e) {
            logger.error("", e);
        }
    }

}