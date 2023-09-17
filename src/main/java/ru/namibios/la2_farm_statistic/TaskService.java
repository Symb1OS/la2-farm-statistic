package ru.namibios.la2_farm_statistic;

import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Getter
public class TaskService {

    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);

    private final Manager manager;

    private TimerTask timerTask;

    public TaskService(Manager manager) {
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

}