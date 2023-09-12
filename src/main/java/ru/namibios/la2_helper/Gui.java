package ru.namibios.la2_helper;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Gui {

    private JTextField profile;

    JTextField locationField;
    JTextField timeField;

    Runner runner;

    public void init() {

        JFrame frame = new JFrame();

        Font timesRoman = new Font("TimesRoman", Font.BOLD, 22);

        Container contentPane = frame.getContentPane();

        contentPane.setLayout(new GridLayout(4,1));

        JLabel professionNameLabel = new JLabel("Profile: ");
        profile = new JTextField(Config.instance().getProfile().getProfileName());
        profile.setEditable(false);

        JLabel locationLabel = new JLabel("Location: ");
        locationField = new JTextField();

        JLabel timeLabel = new JLabel("Timer: ");
        timeField = new JTextField("5");
        timeField.setFont(timesRoman);
        timeField.setHorizontalAlignment(SwingConstants.CENTER);

        contentPane.add(professionNameLabel);
        contentPane.add(profile);

        contentPane.add(locationLabel);
        contentPane.add(locationField);

        contentPane.add(timeLabel);
        contentPane.add(timeField);

        JButton startBtn = new JButton("start");
        ActionListener start = new StartAction(this);
        startBtn.addActionListener(start);

        JButton stopBtn = new JButton("stop");
        ActionListener stop = new StopAction(this);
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