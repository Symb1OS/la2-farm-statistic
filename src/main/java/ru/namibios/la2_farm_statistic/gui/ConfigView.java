package ru.namibios.la2_farm_statistic.gui;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.Config;
import ru.namibios.la2_farm_statistic.Manager;

import javax.swing.*;
import java.awt.*;

public class ConfigView {

    private static final Logger logger = LoggerFactory.getLogger(ConfigView.class);

    private final Manager manager;

    public ConfigView(Manager manager) {
        this.manager = manager;
    }

    public void initConfig() {
        JFrame frame = new JFrame();

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new GridLayout(2, 2));

        JTextField timer = new JTextField(String.valueOf(Config.instance().getConfigFile().getTimer()));

        contentPane.add(new JLabel("Timer(Minutes)"));
        contentPane.add(timer);

        JButton screen = new JButton("Screen area");
        screen.addActionListener(e -> {
            manager.showScreen();
        });
        contentPane.add(screen);

        JButton save = new JButton("Save");
        save.addActionListener(e -> {
           try {
               Config.instance().getConfigFile().setTimer(Long.parseLong(timer.getText().trim()));
               manager.updateConfig();
            } catch (Exception ee) {
               logger.error("", ee);
            }
            frame.dispose();
        });
        contentPane.add(save);

        frame.setBounds(new Rectangle(0,0,300,100));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setResizable(false);
        frame.setVisible(true);
    }

}