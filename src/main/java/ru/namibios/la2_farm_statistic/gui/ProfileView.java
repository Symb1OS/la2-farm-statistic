package ru.namibios.la2_farm_statistic.gui;

import lombok.Getter;
import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.PathLoader;
import ru.namibios.la2_farm_statistic.dto.Gear;
import ru.namibios.la2_farm_statistic.dto.GearItem;
import ru.namibios.la2_farm_statistic.dto.Profile;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

@Getter
public class ProfileView {

    private static final String DEF = "0";

    private static final int UI_DYES = 4;
    private static final int UI_AGATHIONS = 5;
    private static final int UI_JEWELS = 6;
    private static final int UI_TALISMANS = 6;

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
    private GearContainer braceletAgathions;
    private GearContainer braceletTalisman;

    private List<GearContainer> jewels;
    private List<GearContainer> talismans;
    private List<GearContainer> agathions;
    private List<GearContainer> dyes;
    private List<GearContainer> dolls;

    public ProfileView(Manager manager) {
        this.manager = manager;
    }

    public void init(Profile profile) {
        JFrame frame = new JFrame();

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new GridLayout(65,2));

        cbProfession = new JComboBox<>(
                manager.getProfileService()
                .loadFile(PathLoader.classes())
                .stream()
                .sorted()
                .toArray(String[]::new));

        contentPane.add(new JLabel("Profile name:"));
        profileNameF = new JTextField(profile != null ? profile.getPropertyFileName() : "");
        contentPane.add(profileNameF);

        contentPane.add(new JLabel("Profession:"));
        contentPane.add(cbProfession);

        contentPane.add(new JLabel("Lvl:"));
        lvlF = new JTextField(new NumberDocument(), DEF, 0);
        contentPane.add(lvlF);

        contentPane.add(new JLabel("P.Atk:"));
        pAtkF = new JTextField(new NumberDocument(), DEF, 0);
        contentPane.add(pAtkF);

        contentPane.add(new JLabel("M.Atk:"));
        mAtkF = new JTextField(new NumberDocument(), DEF, 0);
        contentPane.add(mAtkF);

        contentPane.add(new JLabel("P.Def:"));
        pDefF = new JTextField(new NumberDocument(), DEF, 0);
        contentPane.add(pDefF);

        contentPane.add(new JLabel("M.Def:"));
        mDefF = new JTextField(new NumberDocument(), DEF, 0);
        contentPane.add(mDefF);

        contentPane.add(new JLabel("STR:"));
        strength = new JTextField(new NumberDocument(), DEF, 0);
        contentPane.add(strength);

        contentPane.add(new JLabel("DEX:"));
        dexterity = new JTextField(new NumberDocument(), DEF, 0);
        contentPane.add(dexterity);

        contentPane.add(new JLabel("CON:"));
        constitution = new JTextField(new NumberDocument(), DEF, 0);
        contentPane.add(constitution);

        contentPane.add(new JLabel("INT:"));
        intelligence = new JTextField(new NumberDocument(), DEF, 0);
        contentPane.add(intelligence);

        contentPane.add(new JLabel("WIT:"));
        wit = new JTextField(new NumberDocument(), DEF, 0);
        contentPane.add(wit);

        contentPane.add(new JLabel("MEN:"));
        mental = new JTextField(new NumberDocument(), DEF,0);
        contentPane.add(mental);

        contentPane.add(new JLabel("Head accessories 1:"));
        headAccessories1 = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("head_accessories_1")));
        contentPane.add(headAccessories1);

        contentPane.add(new JLabel("Head accessories 2:"));
        headAccessories2 = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("head_accessories_2")));
        contentPane.add(headAccessories2);

        contentPane.add(new JLabel("Helmet:"));
        helmet = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("helmet")));
        contentPane.add(helmet);

        contentPane.add(new JLabel("Chest:"));
        chest = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("chest")));
        contentPane.add(chest);

        contentPane.add(new JLabel("Legs:"));
        legs = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("legs")));
        contentPane.add(legs);

        contentPane.add(new JLabel("Gloves:"));
        gloves = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("gloves")));
        contentPane.add(gloves);

        contentPane.add(new JLabel("Boots:"));
        boots = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("boots")));
        contentPane.add(boots);

        contentPane.add(new JLabel("Belt:"));
        belt = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("belt")));
        contentPane.add(belt);

        contentPane.add(new JLabel("Cloak:"));
        cloak = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("cloak")));
        contentPane.add(cloak);

        contentPane.add(new JLabel("Weapon:"));
        weapon = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("weapon")));
        contentPane.add(weapon);

        contentPane.add(new JLabel("Sigil:"));
        sigil = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("sigil")));
        contentPane.add(sigil);

        contentPane.add(new JLabel("Pendant:"));
        pendant = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("pendant")));
        contentPane.add(pendant);

        contentPane.add(new JLabel("Necklace:"));
        necklace = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("necklace")));
        contentPane.add(necklace);

        List<String> earring = manager.getProfileService().loadFile(PathLoader.gear("earring"));

        contentPane.add(new JLabel("Earring 1:"));
        earring1 = new GearContainer(earring);
        contentPane.add(earring1);

        contentPane.add(new JLabel("Earring 2:"));
        earring2 = new GearContainer(earring);
        contentPane.add(earring2);

        List<String> ring = manager.getProfileService().loadFile(PathLoader.gear("ring"));

        contentPane.add(new JLabel("Ring 1:"));
        ring1 = new GearContainer(ring);
        contentPane.add(ring1);

        contentPane.add(new JLabel("Ring 2:"));
        ring2 = new GearContainer(ring);
        contentPane.add(ring2);

        contentPane.add(new JLabel("Brooches"));
        brooches = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("brooches")));
        contentPane.add(brooches);

        List<String> jewel = manager.getProfileService().loadFile(PathLoader.gear("jewel"));

        jewels = new ArrayList<>();
        initList("Jewel", contentPane, jewels, UI_JEWELS, jewel);

        contentPane.add(new JLabel("Talisman bracelet"));
        braceletTalisman = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("bracelet_talisman")));
        contentPane.add(braceletTalisman);

        List<String> talisman = manager.getProfileService().loadFile(PathLoader.gear("talisman"));

        talismans = new ArrayList<>();
        initList("Talisman", contentPane, talismans, UI_TALISMANS, talisman);

        contentPane.add(new JLabel("Agathion bracelet"));
        braceletAgathions = new GearContainer(manager.getProfileService().loadFile(PathLoader.gear("bracelet_agathions")));
        contentPane.add(braceletAgathions);

        List<String> agathion = manager.getProfileService().loadFile(PathLoader.gear("agathion"));

        agathions = new ArrayList<>();
        initList("Agathion ", contentPane, agathions, UI_AGATHIONS, agathion);

        List<String> dye = manager.getProfileService().loadFile(PathLoader.gear("dye"));

        dyes = new ArrayList<>();
        initList("Dye ", contentPane, dyes, UI_DYES, dye);

        dolls = new ArrayList<>();

        List<String> doll = manager.getProfileService().loadFile(PathLoader.gear("doll"));
        initList("Doll ", contentPane, dolls, 10, doll);

        if (profile != null) {

            cbProfession.setSelectedItem(profile.getProfession());
            lvlF.setText(String.valueOf(profile.getLvl()));
            pAtkF.setText(String.valueOf(profile.getPAtk()));
            mAtkF.setText(String.valueOf(profile.getMAtk()));
            pDefF.setText(String.valueOf(profile.getPDef()));
            mDefF.setText(String.valueOf(profile.getMDef()));
            strength.setText(String.valueOf(profile.getStrength()));
            dexterity.setText(String.valueOf(profile.getDexterity()));
            constitution.setText(String.valueOf(profile.getConstitution()));
            intelligence.setText(String.valueOf(profile.getIntelligence()));
            wit.setText(String.valueOf(profile.getWit()));
            mental.setText(String.valueOf(profile.getMental()));

            Gear gear = profile.getGear();
            if (gear != null) {
                headAccessories1.setGearItem(gear.getHeadAccessories1());
                headAccessories2.setGearItem(gear.getHeadAccessories2());
                helmet.setGearItem(gear.getHelmet());
                chest.setGearItem(gear.getChest());
                legs.setGearItem(gear.getLegs());
                gloves.setGearItem(gear.getGloves());
                boots.setGearItem(gear.getBoots());
                belt.setGearItem(gear.getBelt());
                cloak.setGearItem(gear.getCloak());
                weapon.setGearItem(gear.getWeapon());
                sigil.setGearItem(gear.getSigil());
                pendant.setGearItem(gear.getPendant());

                necklace.setGearItem(gear.getNecklace());
                ring1.setGearItem(gear.getRing1());
                ring2.setGearItem(gear.getRing2());
                earring1.setGearItem(gear.getEarring1());
                earring2.setGearItem(gear.getEarring2());

                brooches.setGearItem(gear.getBrooches());
                braceletTalisman.setGearItem(gear.getBraceletTalisman());
                braceletAgathions.setGearItem(gear.getBraceletAgathions());

                List<GearItem> gearJewels = gear.getJewels();
                for (int i = 0; i < gearJewels.size(); i++) {
                    GearItem gearItem = gearJewels.get(i);
                    GearContainer gearContainer = jewels.get(i);
                    gearContainer.setGearItem(gearItem);
                }

                List<GearItem> gearTalismans = gear.getTalismans();
                for (int i = 0; i < gearTalismans.size(); i++) {
                    GearItem gearItem = gearTalismans.get(i);
                    GearContainer gearContainer = talismans.get(i);
                    gearContainer.setGearItem(gearItem);
                }

                List<GearItem> gearAgathions = gear.getAgathions();
                for (int i = 0; i < gearAgathions.size(); i++) {
                    GearItem gearItem = gearAgathions.get(i);
                    GearContainer gearContainer = agathions.get(i);
                    gearContainer.setGearItem(gearItem);
                }

                List<GearItem> gearDyes = gear.getDyes();
                for (int i = 0; i < gearDyes.size(); i++) {
                    GearItem gearItem = gearDyes.get(i);
                    GearContainer gearContainer = dyes.get(i);
                    gearContainer.setGearItem(gearItem);
                }

                List<GearItem> gearDolls = gear.getDolls();
                for (int i = 0; i < gearDolls.size(); i++) {
                    GearItem gearItem = gearDolls.get(i);
                    GearContainer gearContainer = dolls.get(i);
                    gearContainer.setGearItem(gearItem);
                }

            }
        }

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

    private void initList(String name, Container contentPane, List<GearContainer> containerList, Integer count, List<String> variableList) {
        int size = count != null ? count : variableList.size() - 1;
        for (int i = 0; i < size; i++) {
            contentPane.add(new JLabel(name + (i + 1)));
            GearContainer container = new GearContainer(variableList);
            contentPane.add(container);
            containerList.add(container);
        }
    }
}