package ru.namibios.la2_helper.gui;

import ru.namibios.la2_helper.Config;
import ru.namibios.la2_helper.Manager;
import ru.namibios.la2_helper.dto.FarmSession;
import ru.namibios.la2_helper.dto.Loot;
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
        ResultView resultView = manager.getResultView();

        String location = resultView.getLocationField().getText();
        Long adenaValue = StringUtils.defLongIfEmpty(resultView.getAdena().getText(), "0");
        Long expValue = StringUtils.defLongIfEmpty(resultView.getExp().getText(), "0");
        Long lCoinValue = StringUtils.defLongIfEmpty(resultView.getLCoin().getText().trim(), "0");

        manager.getExportService().saveLoot(screen, location,expValue, adenaValue, lCoinValue);
        manager.getExportService().saveSession(new FarmSession(Config.instance().getProfile(), new Loot(location, expValue, adenaValue, lCoinValue)));

        frame.dispose();
    }

}