package ru.namibios.la2_farm_statistic.gui;

import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.TaskService;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartAction implements ActionListener {

    private Manager manager;

    public StartAction( Manager manager) {
        this.manager = manager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        TaskService taskService = manager.getTaskService();
        taskService.startTimer();
    }
}
