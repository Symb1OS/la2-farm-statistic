package ru.namibios.la2_farm_statistic.gui;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.dto.Profile;
import ru.namibios.la2_farm_statistic.mapper.ProfileMapper;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProfileAction implements ActionListener {

    private static final Logger logger = LoggerFactory.getLogger(ProfileAction.class);

    private final JFrame frame;
    private final Manager manager;
    private final ProfileView profileView;
    private final ProfileMapper profileMapper = new ProfileMapper();

    public ProfileAction(JFrame frame, Manager manager, ProfileView profileView) {
        this.frame = frame;
        this.manager = manager;
        this.profileView = profileView;

        frame.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String profileName = profileView.getProfileNameF().getText().trim();
        if (profileName.isEmpty()) {
            logger.info("Enter profile name");
            manager.showErrorDialog(MessageDialog.ENTER_PROFILE_NAME);
            return;
        }

        Profile profile = profileMapper.map(profileView);

        manager.getProfileService().saveProfile(profile);
        manager.updateGui();

        frame.dispose();
    }
}