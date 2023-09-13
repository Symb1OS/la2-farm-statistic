package ru.namibios.la2_helper;

import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_helper.utils.DateUtils;
import ru.namibios.la2_helper.utils.StringUtils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

@Getter
public class Service {

    private static final Logger logger = LoggerFactory.getLogger(Screen.class);

    private final Manager manager;

    private Runner runner;

    public Service(Manager manager) {
        this.manager = manager;
    }

    public void startTimer() {
        if (runner != null && runner.isRunning()) {
            logger.info("timer is already running");
            return;
        }

        runner = new Runner(manager, manager.gui.timeField);
        new Thread(runner).start();
    }

    public boolean stopTimer() {
        if (runner != null) {
            runner.setInterrupt(true);
            runner.setRunning(false);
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

    public void saveLoot(Screen screen, String location, String expValue, String adenaValue, String lCoinValue) {
        try {

            String format = "adena_%s__exp_%s__lcoin_%s__%s__%s__%s.jpg";
            String name = String.format(format, adenaValue, expValue, lCoinValue, StringUtils.replaceSpace(location), 5, DateUtils.getYYYY_MM_DD_HH_MM_SS());

            saveScreen(screen, name);

        } catch (Exception e) {
            logger.error("", e);
        }
    }

    public Screen makeScreen() {
        Screen screen = new Screen(Config.instance().getFullScreen());
        screen.toZone(Config.instance().getZone());
        return screen;
    }

}