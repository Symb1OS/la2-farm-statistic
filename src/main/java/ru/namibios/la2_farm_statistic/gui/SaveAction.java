package ru.namibios.la2_farm_statistic.gui;

import ru.namibios.la2_farm_statistic.Config;
import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.dto.FarmSession;
import ru.namibios.la2_farm_statistic.dto.Loot;
import ru.namibios.la2_farm_statistic.objects.Screen;
import ru.namibios.la2_farm_statistic.utils.StringUtils;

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

        String location = ((String) resultView.getLocationField().getSelectedItem());
        Long adenaValue = StringUtils.defLongIfEmpty(resultView.getAdena().getText(), "0");
        Long expValue = StringUtils.defLongIfEmpty(resultView.getExp().getText(), "0");
        Long lCoinValue = StringUtils.defLongIfEmpty(resultView.getLCoin().getText().trim(), "0");

        manager.getExportService().saveLoot(screen, location);
        manager.getExportService().saveSession(
                new FarmSession(
                        Config.instance().getProfile(),
                        new Loot(location, expValue, adenaValue, lCoinValue)));

        frame.dispose();
    }

}