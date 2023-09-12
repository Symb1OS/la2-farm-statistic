package ru.namibios.la2_helper;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StopAction implements ActionListener {

    private final Gui gui;

    public StopAction(Gui gui) {
        this.gui = gui;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gui.runner != null) {
            gui.runner.setInterrupt(true);
            gui.timeField.setText("5");
        }
    }
}