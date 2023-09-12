package ru.namibios.la2_helper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Service {

    private static final Logger logger = LoggerFactory.getLogger(Screen.class);

    private Gui gui;
    private Result result;

    public void makeScreen() {
        try {

            Screen screen = new Screen(Config.instance().getFullScreen(), false);


        } catch (Exception e) {
            logger.error("", e);
        }
    }

    public void saveLoot() {
        try {

            Screen screen = new Screen(Config.instance().getFullScreen(), false);
            screen.toZone(Config.instance().getZone());

            String location = gui.locationField.getText();
            String time = gui.timeField.getText();

            String exp = result.exp.getText();
            String adena = result.adena.getText();
            String lCoin = result.lCoin.getText();

            String name = null;
            screen.saveImage(Config.instance().getProfile().getProfileName(), name);

        } catch (Exception e) {
            logger.error("", e);
        }
    }
}
