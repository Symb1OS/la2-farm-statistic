package ru.namibios.la2_farm_statistic.gui;

import lombok.Getter;
import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.PathLoader;
import ru.namibios.la2_farm_statistic.dto.Gear;
import ru.namibios.la2_farm_statistic.dto.Profile;

import javax.swing.*;
import java.awt.*;
import java.util.List;

@Getter
public class ProfileView {

    private static final String DEF = "0";

    private final Manager manager;

    private JTextField profileNameF;
    private JComboBox<String> cbProfession;
    private JTextField lvlF;
    private JTextField pAtkF;
    private JTextField mAtkF;
    private JTextField pDefF;
    private JTextField mDefF;

    private JTextField strength;
    private JTextField dexterity;
    private JTextField constitution;
    private JTextField intelligence;
    private JTextField wit;
    private JTextField mental;

    private GearContainer headAccessories1;
    private GearContainer headAccessories2;
    private GearContainer helmet;
    private GearContainer chest;
    private GearContainer legs;
    private GearContainer gloves;
    private GearContainer boots;
    private GearContainer belt;
    private GearContainer cloak;
    private GearContainer weapon;
    private GearContainer sigil;
    private GearContainer pendant;

    private GearContainer necklace;
    private GearContainer earring1;
    private GearContainer earring2;
    private GearContainer ring1;
    private GearContainer ring2;

    private GearContainer brooches;
    private GearContainer jewel1;
    private GearContainer jewel2;
    private GearContainer jewel3;
    private GearContainer jewel4;
    private GearContainer jewel5;
    private GearContainer jewel6;

    private GearContainer braceletTalisman;
    private GearContainer talisman1;
    private GearContainer talisman2;
    private GearContainer talisman3;
    private GearContainer talisman4;
    private GearContainer talisman5;
    private GearContainer talisman6;

    private GearContainer braceletAgathions;
    private GearContainer agathion1;
    private GearContainer agathion2;
    private GearContainer agathion3;
    private GearContainer agathion4;
    private GearContainer agathion5;

    private GearContainer dye1;
    private GearContainer dye2;
    private GearContainer dye3;
    private GearContainer dye4;

    private GearContainer doll1;
    private GearContainer doll2;
    private GearContainer doll3;
    private GearContainer doll4;
    private GearContainer doll5;
    private GearContainer doll6;
    private GearContainer doll7;
    private GearContainer doll8;

    public ProfileView(Manager manager) {
        this.manager = manager;
    }

    public void init(Profile profile) {
        JFrame frame = new JFrame();

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new GridLayout(63,2));

        String[] mode = manager.getProfileService().loadClasses().stream().sorted().toArray(String[]::new);
        cbProfession = new JComboBox<>(mode);

        if (profile != null) {
            cbProfession.setSelectedItem(profile.getProfession());
        }

        contentPane.add(new JLabel("Profile name:"));
        profileNameF = new JTextField(profile != null ? profile.getPropertyFileName() : "");
        contentPane.add(profileNameF);

        contentPane.add(new JLabel("Profession:"));
        contentPane.add(cbProfession);

        contentPane.add(new JLabel("Lvl:"));
        lvlF = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getLvl() : DEF), 0);
        contentPane.add(lvlF);

        contentPane.add(new JLabel("P.Atk:"));
        pAtkF = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getPAtk() :DEF), 0);
        contentPane.add(pAtkF);

        contentPane.add(new JLabel("M.Atk:"));
        mAtkF = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getMAtk() : DEF), 0);
        contentPane.add(mAtkF);

        contentPane.add(new JLabel("P.Def:"));
        pDefF = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getPDef() : DEF), 0);
        contentPane.add(pDefF);

        contentPane.add(new JLabel("M.Def:"));
        mDefF = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getMDef() : DEF), 0);
        contentPane.add(mDefF);

        contentPane.add(new JLabel("STR:"));
        strength = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getStrength() : DEF), 0);
        contentPane.add(strength);

        contentPane.add(new JLabel("DEX:"));
        dexterity = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getDexterity() : DEF), 0);
        contentPane.add(dexterity);

        contentPane.add(new JLabel("CON:"));
        constitution = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getConstitution() : DEF), 0);
        contentPane.add(constitution);

        contentPane.add(new JLabel("INT:"));
        intelligence = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getIntelligence() : DEF), 0);
        contentPane.add(intelligence);

        contentPane.add(new JLabel("WIT:"));
        wit = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getWit() : DEF), 0);
        contentPane.add(wit);

        contentPane.add(new JLabel("MEN:"));
        mental = new JTextField(new NumberDocument(), String.valueOf(profile != null ? profile.getMental() : DEF), 0);
        contentPane.add(mental);

        Gear gear = profile != null
                ? profile.getGear()
                : new Gear();

        contentPane.add(new JLabel("Head accessories 1:"));
        headAccessories1 = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("head_accessories_1")), gear.getHeadAccessories1());
        contentPane.add(headAccessories1);

        contentPane.add(new JLabel("Head accessories 2:"));
        headAccessories2 = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("head_accessories_2")), gear.getHeadAccessories2());
        contentPane.add(headAccessories2);

        contentPane.add(new JLabel("Helmet:"));
        helmet = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("helmet")), gear.getHelmet());
        contentPane.add(helmet);

        contentPane.add(new JLabel("Chest:"));
        chest = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("chest")), gear.getChest());
        contentPane.add(chest);

        contentPane.add(new JLabel("Legs:"));
        legs = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("legs")), gear.getLegs());
        contentPane.add(legs);

        contentPane.add(new JLabel("Gloves:"));
        gloves = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("gloves")), gear.getGloves());
        contentPane.add(gloves);

        contentPane.add(new JLabel("Boots:"));
        boots = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("boots")), gear.getBoots());
        contentPane.add(boots);

        contentPane.add(new JLabel("Belt:"));
        belt = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("belt")), gear.getBelt());
        contentPane.add(belt);

        contentPane.add(new JLabel("Cloak:"));
        cloak = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("cloak")), gear.getCloak());
        contentPane.add(cloak);

        contentPane.add(new JLabel("Weapon:"));
        weapon = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("weapon")), gear.getWeapon());
        contentPane.add(weapon);

        contentPane.add(new JLabel("Sigil:"));
        sigil = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("sigil")), gear.getSigil());
        contentPane.add(sigil);

        contentPane.add(new JLabel("Pendant:"));
        pendant = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("pendant")), gear.getPendant());
        contentPane.add(pendant);

        contentPane.add(new JLabel("Necklace:"));
        necklace = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("necklace")), gear.getNecklace());
        contentPane.add(necklace);

        List<String> earring = manager.getProfileService().loadFile(PathLoader.gear("earring"));

        contentPane.add(new JLabel("Earring 1:"));
        earring1 = new GearContainer(earring, gear.getEarring1());
        contentPane.add(earring1);

        contentPane.add(new JLabel("Earring 2:"));
        earring2 = new GearContainer(earring, gear.getEarring2());
        contentPane.add(earring2);

        List<String> ring = manager.getProfileService().loadFile(PathLoader.gear("ring"));

        contentPane.add(new JLabel("Ring 1:"));
        ring1 = new GearContainer(ring, gear.getRing1());
        contentPane.add(ring1);

        contentPane.add(new JLabel("Ring 2:"));
        ring2 = new GearContainer(ring, gear.getRing2());
        contentPane.add(ring2);

        contentPane.add(new JLabel("Brooches"));
        brooches = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("brooches")), gear.getBrooches());
        contentPane.add(brooches);

        List<String> jewel = manager.getProfileService().loadFile(PathLoader.gear("jewel"));

        contentPane.add(new JLabel("Jewel 1"));
        jewel1 = new GearContainer(jewel, gear.getJewel1());
        contentPane.add(jewel1);

        contentPane.add(new JLabel("Jewel 2"));
        jewel2 = new GearContainer(jewel, gear.getJewel2());
        contentPane.add(jewel2);

        contentPane.add(new JLabel("Jewel 3"));
        jewel3 = new GearContainer(jewel, gear.getJewel3());
        contentPane.add(jewel3);

        contentPane.add(new JLabel("Jewel 4"));
        jewel4 = new GearContainer(jewel, gear.getJewel4());
        contentPane.add(jewel4);

        contentPane.add(new JLabel("Jewel 5"));
        jewel5 = new GearContainer(jewel, gear.getJewel5());
        contentPane.add(jewel5);

        contentPane.add(new JLabel("Jewel 6"));
        jewel6 = new GearContainer(jewel, gear.getJewel6());
        contentPane.add(jewel6);

        contentPane.add(new JLabel("Talisman bracelet"));
        braceletTalisman = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("bracelet_talisman")), gear.getBraceletTalisman());
        contentPane.add(braceletTalisman);

        List<String> talisman = manager.getProfileService().loadFile(PathLoader.gear("talisman"));

        contentPane.add(new JLabel("Talisman 1"));
        talisman1 = new GearContainer(talisman, gear.getTalisman1());
        contentPane.add(talisman1);

        contentPane.add(new JLabel("Talisman 2"));
        talisman2 = new GearContainer(talisman, gear.getTalisman2());
        contentPane.add(talisman2);

        contentPane.add(new JLabel("Talisman 3"));
        talisman3 = new GearContainer(talisman, gear.getTalisman3());
        contentPane.add(talisman3);

        contentPane.add(new JLabel("Talisman 4"));
        talisman4 = new GearContainer(talisman, gear.getTalisman4());
        contentPane.add(talisman4);

        contentPane.add(new JLabel("Talisman 5"));
        talisman5 = new GearContainer(talisman, gear.getTalisman5());
        contentPane.add(talisman5);

        contentPane.add(new JLabel("Talisman 6"));
        talisman6 = new GearContainer(talisman, gear.getTalisman6());
        contentPane.add(talisman6);

        contentPane.add(new JLabel("Agathion bracelet"));
        braceletAgathions = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("bracelet_agathions")), gear.getBraceletAgathions());
        contentPane.add(braceletAgathions);

        List<String> agathion = manager.getProfileService().loadFile(PathLoader.gear("agathion"));

        contentPane.add(new JLabel("Agathion 1"));
        agathion1 = new GearContainer(agathion, gear.getAgathion1());
        contentPane.add(agathion1);

        contentPane.add(new JLabel("Agathion 2"));
        agathion2 = new GearContainer(agathion, gear.getAgathion2());
        contentPane.add(agathion2);

        contentPane.add(new JLabel("Agathion 3"));
        agathion3 = new GearContainer(agathion, gear.getAgathion3());
        contentPane.add(agathion3);

        contentPane.add(new JLabel("Agathion 4"));
        agathion4 = new GearContainer(agathion, gear.getAgathion4());
        contentPane.add(agathion4);

        contentPane.add(new JLabel("Agathion 5"));
        agathion5 = new GearContainer(agathion, gear.getAgathion5());
        contentPane.add(agathion5);

        List<String> dye = manager.getProfileService().loadFile(PathLoader.gear("dye"));

        contentPane.add(new JLabel("Dye 1"));
        dye1 = new GearContainer(dye, gear.getDye1());
        contentPane.add(dye1);

        contentPane.add(new JLabel("Dye 2"));
        dye2 = new GearContainer(dye, gear.getDye2());
        contentPane.add(dye2);

        contentPane.add(new JLabel("Dye 3"));
        dye3 = new GearContainer(dye, gear.getDye3());
        contentPane.add(dye3);

        contentPane.add(new JLabel("Dye 4"));
        dye4 = new GearContainer(dye, gear.getDye4());
        contentPane.add(dye4);

        List<String> doll = manager.getProfileService().loadFile(PathLoader.gear("doll"));

        contentPane.add(new JLabel("Doll 1"));
        doll1 = new GearContainer(doll, gear.getDoll1());
        contentPane.add(doll1);

        contentPane.add(new JLabel("Doll 2"));
        doll2 = new GearContainer(doll, gear.getDoll2());
        contentPane.add(doll2);

        contentPane.add(new JLabel("Doll 3"));
        doll3 = new GearContainer(doll, gear.getDoll3());
        contentPane.add(doll3);

        contentPane.add(new JLabel("Doll 4"));
        doll4 = new GearContainer(doll, gear.getDoll4());
        contentPane.add(doll4);

        contentPane.add(new JLabel("Doll 5"));
        doll5 = new GearContainer(doll, gear.getDoll5());
        contentPane.add(doll5);

        contentPane.add(new JLabel("Doll 6"));
        doll6 = new GearContainer(doll, gear.getDoll6());
        contentPane.add(doll6);

        contentPane.add(new JLabel("Doll 7"));
        doll7 = new GearContainer(doll, gear.getDoll7());
        contentPane.add(doll7);

        contentPane.add(new JLabel("Doll 8"));
        doll8 = new GearContainer(doll, gear.getDoll8());
        contentPane.add(doll8);

        JButton delete = new JButton("Delete");
        delete.setEnabled(profile != null && !profile.isDefault());
        delete.addActionListener(new DeleteProfileAction(manager, frame, profile));
        contentPane.add(delete);

        JButton save = new JButton("Save");
        save.addActionListener(new ProfileAction(frame, manager, this));

        contentPane.add(save);

        frame.setBounds(new Rectangle(0,0,600,1080));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}