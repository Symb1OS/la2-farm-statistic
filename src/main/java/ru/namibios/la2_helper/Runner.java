package ru.namibios.la2_helper;

import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;

@Data
public class Runner implements Runnable {

    private static final Logger logger = LoggerFactory.getLogger(Runner.class);

    private String personName;
    private Long time;
    private Integer startDelay;
    private String location;

    public Runner(String personName, Long time, Integer startDelay, String location) {
        this.personName = personName;
        this.time = time;
        this.startDelay = startDelay;
        this.location = location;
    }

    private void screen(Rectangle zone, Rectangle sub) throws AWTException {
        Screen screen = new Screen(zone, false);
        screen.saveImage(personName, time, location, "f");
        if (sub != null) {
            screen.toZone(sub);
            screen.saveImage(personName, time, location, "z");
        }
    }

    private void timer(Long time) throws InterruptedException {
        logger.info("start timer");

        long start = System.currentTimeMillis();
        while (true) {
            long current = System.currentTimeMillis();
            long dif = current - start;
            if ((int) dif % 5000 == 0) {
                logger.info("{} seconds", ((time - dif) / 1000));
                Thread.sleep(1000);
            }
            if (dif >= time)
                break;
        }
        logger.info("stop timer");
    }

    @Override
    public void run() {

        logger.info("start runner");

        try {

            logger.info("time: {} ms", time);
            logger.info("wait {} ms..", startDelay);

            Thread.sleep(startDelay);

            timer(time);

            screen(Config.instance().getFullScreen(), Config.instance().getZone());

        } catch (Exception e) {
            logger.error("",e);
        }

        logger.info("stop runner");
    }
}
