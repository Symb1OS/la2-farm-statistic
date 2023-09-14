package ru.namibios.la2_helper;

import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_helper.dto.FarmSession;
import ru.namibios.la2_helper.objects.Screen;
import ru.namibios.la2_helper.utils.DateUtils;
import ru.namibios.la2_helper.utils.JsonUtils;
import ru.namibios.la2_helper.utils.StringUtils;

import java.io.IOException;

@Getter
public class Service {

    private static final Logger logger = LoggerFactory.getLogger(Screen.class);

    private final Manager manager;

    private TimerTask timerTask;

    public Service(Manager manager) {
        this.manager = manager;
    }

    public void startTimer() {
        if (timerTask != null && timerTask.isRunning()) {
            logger.info("timer is already running");
            return;
        }

        timerTask = new TimerTask(manager, manager.getGui().timeField);
        new Thread(timerTask).start();
    }

    public boolean stopTimer() {
        if (timerTask != null) {
            timerTask.setInterrupt(true);
            timerTask.setRunning(false);
        }

        return true;
    }

    private void saveScreen(Screen screen, String name) {
        try {

            screen.saveImage(Config.instance().getProfile().getProfileName(), name);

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

            String profileName = farmSession.getProfile().getProfileName();
            JsonUtils.toFile(String.format("farm_%s_%s", profileName, DateUtils.getYYYY_MM_DD_HH_MM_SS()), farmSession);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Screen makeScreen() {
        Screen screen = new Screen(Config.instance().getFullScreen());
        screen.toZone(Config.instance().getZone());
        return screen;
    }

}