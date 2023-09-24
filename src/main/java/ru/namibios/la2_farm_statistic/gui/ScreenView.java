package ru.namibios.la2_farm_statistic.gui;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.Config;
import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.PathLoader;

import javax.swing.*;
import java.awt.*;

public class ScreenView {

    private static final Logger logger = LoggerFactory.getLogger(ScreenView.class);

    private final Manager manager;

    public ScreenView(Manager manager) {
        this.manager = manager;
    }

    public void show() {
        JFrame frame = new JFrame("Область скриншота");

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new BorderLayout());

        ImageIcon icon = new ImageIcon(PathLoader.statsJPG().toString());
        JLabel image = new JLabel(icon);

        contentPane.add(new JLabel("Переместите окно туда, где будет видно ваши статы и результаты фарма. Пример:"), BorderLayout.NORTH);
        contentPane.add(image, BorderLayout.CENTER);

        JButton save = new JButton("Сохранить");
        save.addActionListener(e -> {
            logger.info("Updated screen zone. From: [{} {} {} {}] TO: [{} {} {} {}]",
                    Config.instance().getConfigFile().getZoneX(), Config.instance().getConfigFile().getZoneY(), Config.instance().getConfigFile().getZoneW(), Config.instance().getConfigFile().getZoneH(),
                    frame.getX(), frame.getY(), frame.getWidth(), frame.getHeight());

            Config.instance().getConfigFile().setZoneX(frame.getX());
            Config.instance().getConfigFile().setZoneY(frame.getY());
            Config.instance().getConfigFile().setZoneW(frame.getWidth());
            Config.instance().getConfigFile().setZoneH(frame.getHeight());

            manager.updateConfig();
            frame.dispose();
        });

        contentPane.add(save, BorderLayout.SOUTH);

        frame.setBounds(new Rectangle(Config.instance().getConfigFile().getZoneX(),Config.instance().getConfigFile().getZoneY(),Config.instance().getConfigFile().getZoneW(),Config.instance().getConfigFile().getZoneH()));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setVisible(true);
    }
}