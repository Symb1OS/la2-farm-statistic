package ru.namibios.la2_farm_statistic.gui;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.GearMapper;
import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.dto.Gear;
import ru.namibios.la2_farm_statistic.dto.GearItem;
import ru.namibios.la2_farm_statistic.dto.Profile;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProfileAction implements ActionListener {

    private static final Logger logger = LoggerFactory.getLogger(ProfileAction.class);

    private final JFrame frame;
    private final Manager manager;
    private final ProfileView profileView;

    public ProfileAction(JFrame frame, Manager manager, ProfileView profileView) {
        this.frame = frame;
        this.manager = manager;
        this.profileView = profileView;

        frame.dispose();
    }

    private Integer intValue(JTextField field) {
        if (field != null) {
            String text = field.getText();
            return !text.isEmpty() ? Integer.parseInt(field.getText()) : 0;
        }
        return null;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String profileName = profileView.getProfileNameF().getText();
        if (profileName.isEmpty()) {
            logger.info("Enter profile name");
            manager.showErrorDialog(MessageDialog.ENTER_PROFILE_NAME);
            return;
        }

        Profile profile = new Profile();
        profile.setPropertyFileName(profileName);
        profile.setProfession((String) profileView.getCbMode().getSelectedItem());
        profile.setLvl(intValue(profileView.getLvlF()));
        profile.setPAtk(intValue(profileView.getPAtkF()));
        profile.setMAtk(intValue(profileView.getMAtkF()));
        profile.setPDef(intValue(profileView.getPDefF()));
        profile.setMDef(intValue(profileView.getMDefF()));

        profile.setStrength(intValue(profileView.getStrength()));
        profile.setDexterity(intValue(profileView.getDexterity()));
        profile.setConstitution(intValue(profileView.getConstitution()));
        profile.setIntelligence(intValue(profileView.getIntelligence()));
        profile.setWit(intValue(profileView.getWit()));
        profile.setMental(intValue(profileView.getMental()));

        Gear gear = new GearMapper().map(profileView);
        profile.setGear(gear);

        manager.getProfileService().saveProfile(profile);
        manager.updateGui();

        frame.dispose();
    }
}