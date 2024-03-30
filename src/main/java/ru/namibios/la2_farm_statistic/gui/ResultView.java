package ru.namibios.la2_farm_statistic.gui;

import lombok.Getter;
import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.PathLoader;
import ru.namibios.la2_farm_statistic.objects.Screen;

import javax.swing.*;
import java.awt.*;

@Getter
public class ResultView {

    private final Manager manager;

    JComboBox<String> locationField = new JComboBox<>();

    JTextField exp = new JTextField();

    JTextField adena = new JTextField();

    JTextField lCoin = new JTextField();

    public ResultView(Manager manager) {
        this.manager = manager;
    }

    public void initResult(Screen screen) {

        JFrame frame = new JFrame();

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new BorderLayout());

        ImageIcon icon = new ImageIcon(screen.getScreenShot());
        JLabel label = new JLabel(icon);

        Container container = new Container();
        container.setLayout(new GridLayout(5,2));

        manager.getProfileService()
                .loadFile(PathLoader.locations())
                .forEach(locationField::addItem);

        container.add(new JLabel("Location: "));
        container.add(locationField);

        JTextField addLocField = new JTextField();

        JButton addLocation = new JButton("Add location");
        addLocation.addActionListener(e -> {
            String addedLoc = addLocField.getText();
            if (addedLoc.isEmpty()) {
                manager.showInfoDialog(MessageDialog.EMPTY_LOCATION);
                return;
            }

            manager.getProfileService().saveLocation(addedLoc);
            locationField.addItem(addedLoc);
            addLocField.setText("");
        });

        Container addLocCon = new Container();
        addLocCon.setLayout(new GridLayout(1,2));
        addLocCon.add(addLocField);
        addLocCon.add(addLocation);

        container.add(new JLabel());
        container.add(addLocCon);

        container.add(new JLabel("Exp: "));
        container.add(exp);

        container.add(new JLabel("Adena: "));
        container.add(adena);

        container.add(new JLabel("L Coin: "));
        container.add(lCoin);

        JButton button = new JButton("Сохранить");

        SaveAction saveAction = new SaveAction(manager, frame, screen);

        button.addActionListener(saveAction);

        contentPane.add(container, BorderLayout.NORTH);
        contentPane.add(label, BorderLayout.CENTER);
        contentPane.add(button, BorderLayout.SOUTH);

        frame.setBounds(new Rectangle(0,0,screen.getScreenShot().getWidth(),screen.getScreenShot().getHeight()));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setResizable(false);
        frame.setVisible(true);
    }

}