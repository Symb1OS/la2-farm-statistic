package ru.namibios.la2_helper;

import javax.swing.*;
import java.awt.*;

public class Gui extends JFrame {

    private JTextField profile;
    private JTextField locationField;
    private JTextField timeField;

    private Runner runner;

    public Gui() throws HeadlessException {

        Font timesRoman = new Font("TimesRoman", Font.BOLD, 22);

        Container contentPane = getContentPane();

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
        startBtn.addActionListener(e -> {
            runner = new Runner(locationField, timeField);
            new Thread(runner).start();
        });

        JButton stopBtn = new JButton("stop");
        stopBtn.addActionListener(e -> {
            if (runner != null) {
                runner.setInterrupt(true);
                timeField.setText("5");
            }
        });

        Container buttons = new Container();
        buttons.setLayout(new FlowLayout());
        buttons.add(startBtn);
        buttons.add(stopBtn);

        contentPane.add(startBtn);
        contentPane.add(stopBtn);

        setBounds(new Rectangle(10,800,300,150));

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setAlwaysOnTop(true);
        setResizable(false);
        setVisible(true);
    }

}