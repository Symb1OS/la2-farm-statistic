package ru.namibios.la2_helper;

import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.TimeUnit;

@Data
public class Runner implements Runnable {

    private static final Logger logger = LoggerFactory.getLogger(Runner.class);

    private Long time;
    private JTextField timeField;
    private String location;

    private long start = 0;
    private long dif = 0;
    private long timer = 0;

    private boolean isRunning;
    private boolean isInterrupt;

    public Runner(JTextField locationField, JTextField timeField) {
        this.timeField = timeField;

        this.time = Long.parseLong(timeField.getText()) * 1000 * 60;
        this.timer = time;

        this.isRunning = true;
        this.isInterrupt = false;

        this.location = locationField.getText().isEmpty() ? "unknown" : locationField.getText();
    }

    private void screen(Rectangle zone, Rectangle sub) throws AWTException {
        Screen screen = new Screen(zone, false);
        screen.saveImage(Config.instance().getProfile(), time, location, "f");
        if (sub != null) {
            screen.toZone(sub);
            screen.saveImage(Config.instance().getProfile(), time, location, "z");
            try {
                new Result(screen, time, location);
            } catch (Exception e) {
                logger.error("", e);
            }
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