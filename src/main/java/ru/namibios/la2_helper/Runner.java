package ru.namibios.la2_helper;

import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.util.concurrent.TimeUnit;

@Data
public class Runner implements Runnable {

    private static final Logger logger = LoggerFactory.getLogger(Runner.class);
    private String personName;
    private Long time;
    private JTextField timeField;
    private Integer startDelay;
    private String location;
    private long start = 0;
    private long dif = 0;
    private long timer = 0;
    private boolean isRunning;
    private boolean isInterrupt;

    public Runner(Long time, JTextField timeField) {
        this.time = time;
        this.timeField = timeField;
        this.timer = time;

        this.isRunning = true;
        this.isInterrupt = false;

        this.personName = Config.instance().getPersonName();
        this.location = Config.instance().getLocation();
        this.startDelay = Config.instance().getStartDelay();
    }

    private void screen(Rectangle zone, Rectangle sub) throws AWTException {
        Screen screen = new Screen(zone, false);
        screen.saveImage(personName, time, location, "f");
        if (sub != null) {
            screen.toZone(sub);
            screen.saveImage(personName, time, location, "z");
        }
    }

    private boolean update() {
        long current = System.currentTimeMillis();
        long dif = current - start;

        timer = time - dif;

        if (timer <= 0) {
            logger.info("timer ended");
            return false;
        }

        if (isInterrupt) {
            logger.info("timer stopped");
            return false;
        }

        return true;
    }

    private void render() {
        long minutes = TimeUnit.MILLISECONDS.toMinutes(timer);
        long seconds = TimeUnit.MILLISECONDS.toSeconds( timer  % 60000);

        timeField.setText(String.format("%s:%s", minutes, seconds));
    }

    @Override
    public void run() {

        logger.info("start runner");

        try {

            logger.info("time: {} ms", time);

            start = System.currentTimeMillis();
            while (update()) {
                render();
            }

            if (!isInterrupt) {
                screen(Config.instance().getFullScreen(), Config.instance().getZone());
            }

        } catch (Exception e) {
            logger.error("",e);
        }

        logger.info("stop runner");
    }
}