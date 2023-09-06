package ru.namibios.la2_helper;

import javax.swing.*;
import java.awt.*;

public class Gui extends JFrame {

    private JTextField personNameField;
    private JTextField locationField;
    private JTextField timeField;

    private Runner runner;

    public Gui() throws HeadlessException {

        Font timesRoman = new Font("TimesRoman", Font.BOLD, 22);

        Container contentPane = getContentPane();

        contentPane.setLayout(new GridLayout(4,1));

        JLabel personNameLabel = new JLabel("Nickname: ");
        personNameField = new JTextField(Config.instance().getPersonName());

        JLabel locationLabel = new JLabel("Location: ");
        locationField = new JTextField(Config.instance().getLocation());

        JLabel timeLabel = new JLabel("Timer: ");
        timeField = new JTextField(String.valueOf((long) Config.instance().getTime()));
        timeField.setFont(timesRoman);
        timeField.setHorizontalAlignment(SwingConstants.CENTER);

        Long time = Config.instance().getTime() * 1000 * 60;

        contentPane.add(personNameLabel, BorderLayout.NORTH);
        contentPane.add(personNameField, BorderLayout.NORTH);

        contentPane.add(locationLabel, BorderLayout.NORTH);
        contentPane.add(locationField, BorderLayout.NORTH);

        contentPane.add(timeLabel, BorderLayout.NORTH);
        contentPane.add(timeField, BorderLayout.CENTER);

        JButton startBtn = new JButton("start");
        startBtn.addActionListener(e -> {
            runner = new Runner(time, personNameField.getText(), locationField.getText(), timeField);
            new Thread(runner).start();
        });

        JButton stopBtn = new JButton("stop");
        stopBtn.addActionListener(e -> {
            runner.setInterrupt(true);
        });

        Container buttons = new Container();
        buttons.setLayout(new FlowLayout());
        buttons.add(startBtn, BorderLayout.SOUTH);
        buttons.add(stopBtn, BorderLayout.SOUTH);

        contentPane.add(startBtn, BorderLayout.SOUTH);
        contentPane.add(stopBtn, BorderLayout.SOUTH);

        setBounds(new Rectangle(10,800,300,150));

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setAlwaysOnTop(true);
        setResizable(false);
        setVisible(true);
    }

}