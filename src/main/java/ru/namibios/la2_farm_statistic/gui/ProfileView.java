package ru.namibios.la2_farm_statistic.gui;

import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.PathLoader;
import ru.namibios.la2_farm_statistic.dto.Profile;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ProfileView {

    private static final String DEF_LVL = "1";

    private static final String DEF = "0";

    private final Manager manager;

    public ProfileView(Manager manager) {
        this.manager = manager;
    }

    public void init(Profile profile) {
        JFrame frame = new JFrame();

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new GridLayout(62,2));

        JComboBox<String> cbMode = new JComboBox<>();

        manager.getProfileService().loadClasses().stream().sorted().forEach(cbMode::addItem);
        if (profile != null) {
            cbMode.setSelectedItem(profile.getProfession());
        }

        contentPane.add(new JLabel("Profile name:"));
        JTextField profileNameF = new JTextField(profile != null ? profile.getPropertyFileName() : "");
        contentPane.add(profileNameF);

        contentPane.add(new JLabel("Profession:"));
        contentPane.add(cbMode);

        contentPane.add(new JLabel("Lvl:"));
        JTextField lvlF = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getLvl() : DEF_LVL), 0);
        contentPane.add(lvlF);

        contentPane.add(new JLabel("P.Atk:"));
        JTextField pAtkF = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getPAtk() :DEF), 0);
        contentPane.add(pAtkF);

        contentPane.add(new JLabel("M.Atk:"));
        JTextField mAtkF = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getMAtk() : DEF), 0);
        contentPane.add(mAtkF);

        contentPane.add(new JLabel("P.Def:"));
        JTextField pDefF = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getPDef() : DEF), 0);
        contentPane.add(pDefF);

        contentPane.add(new JLabel("M.Def:"));
        JTextField mDefF = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getMDef() : DEF), 0);
        contentPane.add(mDefF);

            contentPane.add(new JLabel("STR:"));
        JTextField strength = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getStrength() : DEF), 0);
        contentPane.add(strength);

        contentPane.add(new JLabel("DEX:"));
        JTextField dexterity = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getDexterity() : DEF), 0);
        contentPane.add(dexterity);

        contentPane.add(new JLabel("CON:"));
        JTextField constitution = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getConstitution() : DEF), 0);

        contentPane.add(constitution);

        contentPane.add(new JLabel("INT:"));
        JTextField intelligence = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getIntelligence() : DEF), 0);
        contentPane.add(intelligence);

        contentPane.add(new JLabel("WIT:"));
        JTextField wit = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getWit() : DEF), 0);
        contentPane.add(wit);

        contentPane.add(new JLabel("MEN:"));
        JTextField mental = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getMental() : DEF), 0);
        contentPane.add(mental);

        contentPane.add(new JLabel("Head accessories 1:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("head_accessories_1"))));

        contentPane.add(new JLabel("Head accessories 2:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("head_accessories_2"))));

        contentPane.add(new JLabel("Helmet:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("helmet"))));

        contentPane.add(new JLabel("Chest:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("chest"))));

        contentPane.add(new JLabel("Legs:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("legs"))));

        contentPane.add(new JLabel("Gloves:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("gloves"))));

        contentPane.add(new JLabel("Boots:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("boots"))));

        contentPane.add(new JLabel("Belt:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("belt"))));

        contentPane.add(new JLabel("Cloak:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("cloak"))));

        contentPane.add(new JLabel("Weapon:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("weapon"))));

        contentPane.add(new JLabel("Sigil:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("sigil"))));

        contentPane.add(new JLabel("Necklace:"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("necklace"))));

        List<String> earring = manager.getProfileService().loadFile(PathLoader.gear("earring"));

        contentPane.add(new JLabel("Earring 1:"));
        contentPane.add(new GearContainer(earring));

        contentPane.add(new JLabel("Earring 2:"));
        contentPane.add(new GearContainer(earring));

        List<String> ring = manager.getProfileService().loadFile(PathLoader.gear("ring"));

        contentPane.add(new JLabel("Ring 1:"));
        contentPane.add(new GearContainer(ring));

        contentPane.add(new JLabel("Ring 2:"));
        contentPane.add(new GearContainer(ring));

        contentPane.add(new JLabel("Brooches"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("brooches"))));

        List<String> jewel = manager.getProfileService().loadFile(PathLoader.gear("jewel"));

        contentPane.add(new JLabel("Jewel 1"));
        contentPane.add(new GearContainer(jewel));

        contentPane.add(new JLabel("Jewel 2"));
        contentPane.add(new GearContainer(jewel));

        contentPane.add(new JLabel("Jewel 3"));
        contentPane.add(new GearContainer(jewel));

        contentPane.add(new JLabel("Jewel 4"));
        contentPane.add(new GearContainer(jewel));

        contentPane.add(new JLabel("Jewel 5"));
        contentPane.add(new GearContainer(jewel));

        contentPane.add(new JLabel("Jewel 6"));
        contentPane.add(new GearContainer(jewel));

        contentPane.add(new JLabel("Talisman bracelet"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("bracelet_talisman"))));

        List<String> talisman = manager.getProfileService().loadFile(PathLoader.gear("talisman"));

        contentPane.add(new JLabel("Talisman 1"));
        contentPane.add(new GearContainer(talisman));

        contentPane.add(new JLabel("Talisman 2"));
        contentPane.add(new GearContainer(talisman));

        contentPane.add(new JLabel("Talisman 3"));
        contentPane.add(new GearContainer(talisman));

        contentPane.add(new JLabel("Talisman 4"));
        contentPane.add(new GearContainer(talisman));

        contentPane.add(new JLabel("Talisman 5"));
        contentPane.add(new GearContainer(talisman));

        contentPane.add(new JLabel("Talisman 6"));
        contentPane.add(new GearContainer(talisman));

        contentPane.add(new JLabel("Agathion bracelet"));
        contentPane.add(new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("bracelet_agathions"))));

        List<String> agathion = manager.getProfileService().loadFile(PathLoader.gear("agathion"));

        contentPane.add(new JLabel("Agathion 1"));
        contentPane.add(new GearContainer(agathion));

        contentPane.add(new JLabel("Agathion 2"));
        contentPane.add(new GearContainer(agathion));

        contentPane.add(new JLabel("Agathion 3"));
        contentPane.add(new GearContainer(agathion));

        contentPane.add(new JLabel("Agathion 4"));
        contentPane.add(new GearContainer(agathion));

        contentPane.add(new JLabel("Agathion 5"));
        contentPane.add(new GearContainer(agathion));

        List<String> dye = manager.getProfileService().loadFile(PathLoader.gear("dye"));

        contentPane.add(new JLabel("Dye 1"));
        contentPane.add(new GearContainer(dye));

        contentPane.add(new JLabel("Dye 2"));
        contentPane.add(new GearContainer(dye));

        contentPane.add(new JLabel("Dye 3"));
        contentPane.add(new GearContainer(dye));

        contentPane.add(new JLabel("Dye 4"));
        contentPane.add(new GearContainer(dye));

        List<String> doll = manager.getProfileService().loadFile(PathLoader.gear("doll"));

        contentPane.add(new JLabel("Doll 1"));
        contentPane.add(new GearContainer(doll));

        contentPane.add(new JLabel("Doll 2"));
        contentPane.add(new GearContainer(doll));

        contentPane.add(new JLabel("Doll 3"));
        contentPane.add(new GearContainer(doll));

        contentPane.add(new JLabel("Doll 4"));
        contentPane.add(new GearContainer(doll));

        contentPane.add(new JLabel("Doll 5"));
        contentPane.add(new GearContainer(doll));

        contentPane.add(new JLabel("Doll 6"));
        contentPane.add(new GearContainer(doll));

        contentPane.add(new JLabel("Doll 7"));
        contentPane.add(new GearContainer(doll));

        contentPane.add(new JLabel("Doll 8"));
        contentPane.add(new GearContainer(doll));

        JButton delete = new JButton("Delete");
        delete.setEnabled(profile != null && !profile.isDefault());
        delete.addActionListener(new DeleteProfileAction(manager, frame, profile));
        contentPane.add(delete);

        JButton save = new JButton("Save");
        save.addActionListener(new ProfileAction(frame, manager, profileNameF, lvlF, pAtkF, pDefF, mAtkF, mDefF, cbMode));

        contentPane.add(save);

        frame.setBounds(new Rectangle(0,0,600,1080));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}