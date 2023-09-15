package ru.namibios.la2_helper;

import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_helper.dto.FarmSession;
import ru.namibios.la2_helper.dto.Profile;
import ru.namibios.la2_helper.objects.Screen;
import ru.namibios.la2_helper.utils.DateUtils;
import ru.namibios.la2_helper.utils.JsonUtils;
import ru.namibios.la2_helper.utils.StringUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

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