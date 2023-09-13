package ru.namibios.la2_helper.gui;

import ru.namibios.la2_helper.Manager;
import ru.namibios.la2_helper.objects.Screen;
import ru.namibios.la2_helper.utils.StringUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SaveAction implements ActionListener {

    private final Manager manager;
    private final JFrame frame;
    private final Screen screen;

    public SaveAction(Manager manager, JFrame frame, Screen screen) {
        this.manager = manager;
        this.frame = frame;
        this.screen = screen;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Result result = manager.getResult();

        String location = result.getLocationField().getText();
        String adenaValue = StringUtils.defIfEmpty(result.getAdena().getText(), "0");
        String expValue = StringUtils.defIfEmpty(result.getExp().getText(), "0");
        String lCoinValue = StringUtils.defIfEmpty(result.getLCoin().getText().trim(), "0");

        manager.getService().saveLoot(screen, location,expValue, adenaValue, lCoinValue);

        frame.dispose();
    }

}