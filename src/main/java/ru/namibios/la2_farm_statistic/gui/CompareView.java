package ru.namibios.la2_farm_statistic.gui;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.Manager;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CompareView {

    private static final Logger logger = LoggerFactory.getLogger(Manager.class);

    private final Manager manager;

    public CompareView(Manager manager) {
        this.manager = manager;
    }

    public void show() {

        JFrame frame = new JFrame();
        Container contentPane = frame.getContentPane();

        List<String> profiles = manager.getProfileService().loadProfiles();

        contentPane.setLayout(new BorderLayout());

        profiles.removeIf(s -> s.equals("default"));

        Container container = new Container();
        container.setLayout(new GridLayout(profiles.size(), 1));

        for (String profile : profiles) {
            container.add(new JCheckBox(profile));
        }

        JScrollPane jScrollPane = new JScrollPane(container);

        JButton comp = new JButton("Compare");
        comp.addActionListener(e -> {

            List<String> selectedProfiles = Arrays.stream(container.getComponents())
                    .map(component -> (JCheckBox) component)
                    .filter(AbstractButton::isSelected)
                    .map(AbstractButton::getText)
                    .collect(Collectors.toList());

            logger.info("compare profiles: {}", selectedProfiles);
        });

        contentPane.add(jScrollPane, BorderLayout.CENTER);
        contentPane.add(comp, BorderLayout.SOUTH);

        frame.setBounds(new Rectangle(0,0,200,150));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
