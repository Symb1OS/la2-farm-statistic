package ru.namibios.la2_farm_statistic.gui;

import ru.namibios.la2_farm_statistic.Config;
import ru.namibios.la2_farm_statistic.Manager;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StopAction implements ActionListener {

    private final Manager manager;

    public StopAction(Manager manager) {
        this.manager = manager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (manager.getTaskService().stopTimer()) {
            manager.getGui().timeField.setText(String.valueOf(Config.instance().getConfigFile().getTimer()));
        }

    }
}