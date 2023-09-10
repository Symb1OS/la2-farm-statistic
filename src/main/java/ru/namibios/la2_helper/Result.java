package ru.namibios.la2_helper;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class Result extends JFrame {

    private JTextField exp = new JTextField();

    private JTextField adena = new JTextField();

    private JTextField lCoin = new JTextField();

    public Result(Screen screen, Long time, String location) throws HeadlessException {

        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());

        ImageIcon icon = new ImageIcon(screen.getScreenShot());
        JLabel label = new JLabel(icon);

        Container container = new Container();
        container.setLayout(new GridLayout(3,2));

        container.add(new JLabel("Exp: "));
        container.add(exp);

        container.add(new JLabel("Adena: "));
        container.add(adena);

        container.add(new JLabel("L Coin: "));
        container.add(lCoin);

        JButton button = new JButton("Сохранить");
        button.addActionListener(e -> {
            String adenaValue = adena.getText().trim().isEmpty() ? "0" : adena.getText().trim();
            String expValue = exp.getText().trim().isEmpty() ? "0" : exp.getText().trim();
            String lCoinValue = lCoin.getText().trim().isEmpty() ? "0" : lCoin.getText().trim();
            screen.saveImageLoot(Config.instance().getProfile().getProfileName(), time, location, "l", adenaValue, expValue, lCoinValue);
            dispose();
        });

        contentPane.add(container, BorderLayout.NORTH);
        contentPane.add(label, BorderLayout.CENTER);
        contentPane.add(button, BorderLayout.SOUTH);

        setBounds(new Rectangle(0,0,1000,690));

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setAlwaysOnTop(true);
        setResizable(false);
        setVisible(true);
    }

    public static void main(String[] args) throws IOException {

        System.setProperty("configFile", "config");
        System.setProperty("profile", "default");

        Screen screen = new Screen("C:\\games\\toi7.jpg", false);
//        BufferedImage a = ImageIO.read(new File("C:\\games\\toi7.jpg"));
        new Result(screen, 5*60*1000L, "тест");
    }

}
