package ru.namibios.la2_farm_statistic.gui;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.dto.Profile;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DeleteProfileAction implements ActionListener {

    private static final Logger logger = LoggerFactory.getLogger(DeleteProfileAction.class);

    private final Manager manager;
    private final JFrame frame;
    private final Profile profile;

    public DeleteProfileAction(Manager manager, JFrame frame, Profile profile) {
        this.manager = manager;
        this.frame = frame;
        this.profile = profile;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        logger.info("Delete profile : {}", profile.getPropertyFile().getFullname());

        manager.getProfileService().removeProfile(profile);
        manager.updateGui();

        frame.dispose();

    }
}
