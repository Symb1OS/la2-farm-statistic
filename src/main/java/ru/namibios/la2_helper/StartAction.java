package ru.namibios.la2_helper;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartAction implements ActionListener {

    private Gui gui;

    public StartAction(Gui gui) {
        this.gui = gui;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        gui.runner = new Runner(gui.locationField, gui.timeField);
        new Thread(gui.runner).start();
    }
}
