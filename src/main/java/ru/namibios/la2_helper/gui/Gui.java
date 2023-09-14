package ru.namibios.la2_helper.gui;

import lombok.Getter;
import ru.namibios.la2_helper.Config;
import ru.namibios.la2_helper.Manager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

@Getter
public class Gui {

    private Manager manager;

    private JLabel profile;

    public JLabel timeField;

    public Gui(Manager manager) {
        this.manager = manager;
    }

    public void init() {

        JFrame frame = new JFrame();

        Font timesRoman = new Font("TimesRoman", Font.BOLD, 22);

        Container contentPane = frame.getContentPane();

        contentPane.setLayout(new GridLayout(3,1));

        JLabel professionNameLabel = new JLabel("Profile: ");
        profile = new JLabel(Config.instance().getProfile().getProfileName());
        profile.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel timeLabel = new JLabel("Timer: ");
        timeField = new JLabel(String.valueOf(Config.instance().getTimer()));
        timeField.setFont(timesRoman);
        timeField.setHorizontalAlignment(SwingConstants.CENTER);

        contentPane.add(professionNameLabel);
        contentPane.add(profile);

        contentPane.add(timeLabel);
        contentPane.add(timeField);

        JMenuBar menuBar = new JMenuBar();

        JMenu preference = new JMenu("Preference");

        JMenuItem profile = new JMenuItem("Create new profile");
        profile.addActionListener(e -> {
            manager.initProfile();
        });

        preference.add(profile);
        menuBar.add(preference);
        frame.setJMenuBar(menuBar);

        JButton startBtn = new JButton("start");
        ActionListener start = new StartAction(manager);
        startBtn.addActionListener(start);

        JButton stopBtn = new JButton("stop");
        ActionListener stop = new StopAction(manager);
        stopBtn.addActionListener(stop);

        Container buttons = new Container();
        buttons.setLayout(new FlowLayout());
        buttons.add(startBtn);
        buttons.add(stopBtn);

        contentPane.add(startBtn);
        contentPane.add(stopBtn);

        frame.setBounds(new Rectangle(10,800,300,150));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setResizable(false);
        frame.setVisible(true);
    }

}