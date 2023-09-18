package ru.namibios.la2_farm_statistic.gui;

import ru.namibios.la2_farm_statistic.Config;
import ru.namibios.la2_farm_statistic.Manager;

import javax.swing.*;
import java.awt.*;

public class ConfigView {

    private final Manager manager;

    public ConfigView(Manager manager) {
        this.manager = manager;
    }

    public void initConfig() {
        JFrame frame = new JFrame();

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new GridLayout(6, 2));

        JTextField timer = new JTextField(String.valueOf(Config.instance().getTimer()));

        JTextField x = new JTextField(String.valueOf(Config.instance().getZoneX()));
        JTextField y = new JTextField(String.valueOf(Config.instance().getZoneY()));
        JTextField width = new JTextField(String.valueOf(Config.instance().getZoneW()));
        JTextField height = new JTextField(String.valueOf(Config.instance().getZoneH()));

        contentPane.add(new JLabel("Timer(Minutes)"));
        contentPane.add(timer);

        contentPane.add(new JLabel("X"));
        contentPane.add(x);

        contentPane.add(new JLabel("Y"));
        contentPane.add(y);

        contentPane.add(new JLabel("Width"));
        contentPane.add(width);

        contentPane.add(new JLabel("Height"));
        contentPane.add(height);

        contentPane.add(new JLabel());
        JButton save = new JButton("Save");
        contentPane.add(save);

        frame.setBounds(new Rectangle(0,0,300,200));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setResizable(false);
        frame.setVisible(true);
    }

}