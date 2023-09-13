package ru.namibios.la2_helper.gui;

import ru.namibios.la2_helper.Manager;
import ru.namibios.la2_helper.Service;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartAction implements ActionListener {

    private Manager manager;

    public StartAction( Manager manager) {
        this.manager = manager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Service service = manager.getService();
        service.startTimer();
    }
}
