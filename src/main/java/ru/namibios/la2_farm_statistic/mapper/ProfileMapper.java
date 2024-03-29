package ru.namibios.la2_farm_statistic.mapper;

import ru.namibios.la2_farm_statistic.dto.Gear;
import ru.namibios.la2_farm_statistic.dto.Profile;
import ru.namibios.la2_farm_statistic.gui.ProfileView;

import javax.swing.*;

public class ProfileMapper {

    private final GearMapper gearMapper = new GearMapper();

    private Integer intValue(JTextField field) {
        if (field != null) {
            String text = field.getText();
            return !text.isEmpty() ? Integer.parseInt(field.getText()) : 0;
        }
        return null;
    }

    public Profile map(ProfileView profileView) {

        Profile profile = new Profile();

        profile.setPropertyFileName(profileView.getProfileNameF().getText());
        profile.setProfession((String) profileView.getCbProfession().getSelectedItem());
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

        Gear gear = gearMapper.map(profileView);
        profile.setGear(gear);

        return profile;
    }
}
