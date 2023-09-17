package ru.namibios.la2_farm_statistic.gui;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.dto.Profile;
import ru.namibios.la2_farm_statistic.objects.PropertyFile;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProfileAction implements ActionListener {

    private static final Logger logger = LoggerFactory.getLogger(ProfileAction.class);

    private final JFrame frame;
    private final Manager manager;
    private final JTextField profileNameF;
    private final JTextField lvlF;
    private final JTextField pAtkF;
    private final JTextField pDefF;
    private final JTextField mAtkF;
    private final JTextField mDefF;
    private final JComboBox<String> cbMode;

    public ProfileAction(JFrame frame, Manager manager, JTextField profileNameF, JTextField lvlF, JTextField pAtkF, JTextField pDefF, JTextField mAtkF, JTextField mDefF, JComboBox<String> cbMode) {
        this.frame = frame;
        this.manager = manager;
        this.profileNameF = profileNameF;
        this.lvlF = lvlF;
        this.pAtkF = pAtkF;
        this.pDefF = pDefF;
        this.mAtkF = mAtkF;
        this.mDefF = mDefF;
        this.cbMode = cbMode;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String profileName = profileNameF.getText();
        if (profileName.isEmpty()) {
            logger.info("Введите имя профиля");
            manager.showErrorDialog("Введите имя профиля");
            return;
        }

        Profile profile = new Profile();
        profile.setPropertyFile(PropertyFile.profileFile(profileName));
        profile.setProfession((String) cbMode.getSelectedItem());
        profile.setLvl(Integer.valueOf(lvlF.getText()));
        profile.setPAtk(Integer.valueOf(pAtkF.getText()));
        profile.setMAtk(Integer.valueOf(mAtkF.getText()));
        profile.setPDef(Integer.valueOf(pDefF.getText()));
        profile.setMDef(Integer.valueOf(mDefF.getText()));

        manager.getProfileService().saveProfile(profile);
        manager.updateGui();

        frame.dispose();
    }
}