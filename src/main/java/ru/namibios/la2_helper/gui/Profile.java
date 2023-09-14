package ru.namibios.la2_helper.gui;

import ru.namibios.la2_helper.Manager;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Profile {

    private Manager manager;

    public Profile(Manager manager) {
        this.manager = manager;
    }

    public void init() {
        JFrame frame = new JFrame();

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new GridLayout(8,2));

        JComboBox cbMode = new JComboBox();
        try {
            Files.readAllLines(Paths.get("classes")).stream().sorted().forEach(s -> cbMode.addItem(s));
        } catch (IOException e) {
            e.printStackTrace();
        }

        contentPane.add(new JLabel("Profile name:"));
        contentPane.add(new JTextField());

        contentPane.add(new JLabel("Profession:"));
        contentPane.add(cbMode);

        contentPane.add(new JLabel("Lvl:"));
        contentPane.add(new JTextField());

        contentPane.add(new JLabel("P.Atk:"));
        contentPane.add(new JTextField());

        contentPane.add(new JLabel("M.Atk:"));
        contentPane.add(new JTextField());

        contentPane.add(new JLabel("P.Def:"));
        contentPane.add(new JTextField());

        contentPane.add(new JLabel("M.Def:"));
        contentPane.add(new JTextField());

        contentPane.add(new JLabel(""));
        contentPane.add(new JButton("Save"));

        frame.setBounds(new Rectangle(0,0,300,200));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
