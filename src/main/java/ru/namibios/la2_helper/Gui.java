package ru.namibios.la2_helper;

import javax.swing.*;
import java.awt.*;

public class Gui extends JFrame {

    private JTextField timeField;

    private Runner runner;

    public Gui(long timer) throws HeadlessException {

        Container contentPane = getContentPane();

        contentPane.setLayout(new BorderLayout());

        timeField = new JTextField(String.valueOf(timer));

        timeField.setFont(new Font("TimesRoman", Font.BOLD, 22));
        timeField.setHorizontalAlignment(SwingConstants.CENTER);

        Long time = Config.instance().getTime() * 1000 * 60;

        contentPane.add(timeField, BorderLayout.CENTER);

        JButton startBtn = new JButton("start");
        startBtn.addActionListener(e -> {
            runner = new Runner(time, timeField);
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

        contentPane.add(buttons, BorderLayout.SOUTH);

        setBounds(new Rectangle(10,900,200,150));

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setAlwaysOnTop(true);
        setResizable(false);
        setVisible(true);
    }

}