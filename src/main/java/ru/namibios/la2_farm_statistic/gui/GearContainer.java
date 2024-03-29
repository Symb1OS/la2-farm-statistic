package ru.namibios.la2_farm_statistic.gui;

import lombok.Getter;
import ru.namibios.la2_farm_statistic.dto.GearItem;
import ru.namibios.la2_farm_statistic.dto.Profile;

import javax.swing.*;
import java.awt.*;
import java.util.List;

@Getter
public class GearContainer extends Container {

    private final JComboBox<String> gearName;
    private final JTextField gearEnchant;

    public GearContainer(List<String> list) {
        this(list, null);
    }

    public GearContainer(List<String> list, GearItem gearItem) {

        this.setLayout(new GridBagLayout());

        GridBagConstraints constraints = new GridBagConstraints();

        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 0.8;
        constraints.gridy = 0;
        constraints.gridx = 0;

        gearName = new JComboBox<>(list.toArray(String[]::new));
        gearName.setMinimumSize(new Dimension(137, 25));
        gearName.setMaximumSize(new Dimension(137, 25));
        add(gearName, constraints);

        constraints.gridx = 1;
        constraints.weightx = 0.2;

        gearEnchant = new JTextField();
        gearEnchant.setDocument(new NumberDocument());

        add(gearEnchant, constraints);

        if (gearItem != null) {
            gearName.setSelectedItem(gearItem.getName());
            gearEnchant.setText(String.valueOf(gearItem.getEnchant()));
        }
    }
}