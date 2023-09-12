package ru.namibios.la2_helper;

import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Getter
public class Service {

    private static final Logger logger = LoggerFactory.getLogger(Screen.class);

    private Manager manager;
    private Runner runner;

    public Service(Manager manager) {
        this.manager = manager;
    }

    public void startTimer() {
        runner = new Runner(manager, manager.gui.timeField);
        Thread thread = new Thread(runner);
        thread.start();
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
            String name = String.format(format, adenaValue, expValue, lCoinValue, Utils.replaceSpace(location), 5, DateUtils.getYYYY_MM_DD_HH_MM_SS());

            saveScreen(screen, name);

        } catch (Exception e) {
            logger.error("", e);
        }
    }
}
