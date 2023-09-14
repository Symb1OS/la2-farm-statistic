package ru.namibios.la2_helper;

import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.util.concurrent.TimeUnit;

@Data
public class TimerTask implements Runnable {

    private static final Logger logger = LoggerFactory.getLogger(TimerTask.class);

    private Long time;
    private JLabel timeField;
    private String location;

    private Manager manager;

    private long start = 0;
    private long dif = 0;
    private long timer;

    private boolean isRunning;
    private boolean isInterrupt;

    public TimerTask(Manager manager, JLabel timeField) {
        this.manager = manager;
        this.timeField = timeField;

        this.time = Config.instance().getTimer() * 1000 * 60L;
        this.time = 2000L;

        this.timer = time;

        this.isRunning = true;
        this.isInterrupt = false;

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
                manager.initResult();
            }

        } catch (Exception e) {
            logger.error("",e);
        }

        isRunning = false;

        logger.info("stop runner");
    }
}