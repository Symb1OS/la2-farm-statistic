package ru.namibios.la2_helper;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StopAction implements ActionListener {

    private final Manager manager;

    public StopAction(Manager manager) {
        this.manager = manager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (manager.getService().stopTimer()) {
            manager.gui.timeField.setText(String.valueOf(Config.instance().getTimer()));
        }

    }
}