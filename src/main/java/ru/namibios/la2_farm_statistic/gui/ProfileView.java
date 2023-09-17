package ru.namibios.la2_farm_statistic.gui;

import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.dto.Profile;

import javax.swing.*;
import java.awt.*;

public class ProfileView {

    private static final String DEF_LVL = "1";
    private static final String DEF_P_ATK = "0";
    private static final String DEF_P_DEF = "0";
    private static final String DEF_M_ATK = "0";
    private static final String DEF_M_DEF = "0";

    private final Manager manager;

    public ProfileView(Manager manager) {
        this.manager = manager;
    }

    public void init(Profile profile) {
        JFrame frame = new JFrame();

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new GridLayout(8,2));

        JComboBox<String> cbMode = new JComboBox<>();

        manager.getProfileService().loadClasses().stream().sorted().forEach(cbMode::addItem);
        if (profile != null) {
            cbMode.setSelectedItem(profile.getProfession());
        }

        contentPane.add(new JLabel("Profile name:"));
        JTextField profileNameF = new JTextField(profile != null ? profile.getPropertyFile().getName() : "");
        contentPane.add(profileNameF);

        contentPane.add(new JLabel("Profession:"));
        contentPane.add(cbMode);

        contentPane.add(new JLabel("Lvl:"));
        JTextField lvlF = new JTextField(String.valueOf(profile != null ? profile.getLvl() : DEF_LVL));
        contentPane.add(lvlF);

        contentPane.add(new JLabel("P.Atk:"));
        JTextField pAtkF = new JTextField(String.valueOf(profile != null ? profile.getPAtk() :DEF_P_ATK));
        contentPane.add(pAtkF);

        contentPane.add(new JLabel("M.Atk:"));
        JTextField mAtkF = new JTextField(String.valueOf(profile != null ? profile.getMAtk() :DEF_M_ATK));
        contentPane.add(mAtkF);

        contentPane.add(new JLabel("P.Def:"));
        JTextField pDefF = new JTextField(String.valueOf(profile != null ? profile.getPDef() :DEF_P_DEF));
        contentPane.add(pDefF);

        contentPane.add(new JLabel("M.Def:"));
        JTextField mDefF = new JTextField(String.valueOf(profile != null ? profile.getMDef() :DEF_M_DEF));
        contentPane.add(mDefF);

        JButton delete = new JButton("Delete");
        delete.setEnabled(profile != null && !profile.isDefault());
        delete.addActionListener(new DeleteProfileAction(manager, frame, profile));
        contentPane.add(delete);

        JButton save = new JButton("Save");
        save.addActionListener(new ProfileAction(frame, manager, profileNameF, lvlF, pAtkF, pDefF, mAtkF, mDefF, cbMode));

        contentPane.add(save);

        frame.setBounds(new Rectangle(0,0,300,200));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
