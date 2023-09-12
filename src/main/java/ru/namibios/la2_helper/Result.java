package ru.namibios.la2_helper;

import javax.swing.*;
import java.awt.*;

public class Result {

    private final Manager manager;

    JTextField locationField = new JTextField();

    JTextField exp = new JTextField();

    JTextField adena = new JTextField();

    JTextField lCoin = new JTextField();

    public Result(Manager manager) {
        this.manager = manager;
    }


    public void initResult(Screen screen) {

        JFrame frame = new JFrame();

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new BorderLayout());

        ImageIcon icon = new ImageIcon(screen.getScreenShot());
        JLabel label = new JLabel(icon);

        Container container = new Container();
        container.setLayout(new GridLayout(4,2));

        container.add(new JLabel("Location: "));
        container.add(locationField);

        container.add(new JLabel("Exp: "));
        container.add(exp);

        container.add(new JLabel("Adena: "));
        container.add(adena);

        container.add(new JLabel("L Coin: "));
        container.add(lCoin);

        JButton button = new JButton("Сохранить");
        button.addActionListener(e -> {
            String location = locationField.getText();
            String adenaValue = adena.getText().trim().isEmpty() ? "0" : adena.getText().trim();
            String expValue = exp.getText().trim().isEmpty() ? "0" : exp.getText().trim();
            String lCoinValue = lCoin.getText().trim().isEmpty() ? "0" : lCoin.getText().trim();
            manager.getService().saveLoot(screen, location,expValue, adenaValue, lCoinValue);
            frame.dispose();
        });

        contentPane.add(container, BorderLayout.NORTH);
        contentPane.add(label, BorderLayout.CENTER);
        contentPane.add(button, BorderLayout.SOUTH);

        frame.setBounds(new Rectangle(0,0,1000,690));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setResizable(false);
        frame.setVisible(true);
    }

}