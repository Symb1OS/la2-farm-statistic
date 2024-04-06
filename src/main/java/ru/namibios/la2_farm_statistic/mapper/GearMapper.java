package ru.namibios.la2_farm_statistic.mapper;

import ru.namibios.la2_farm_statistic.dto.Gear;
import ru.namibios.la2_farm_statistic.dto.GearItem;
import ru.namibios.la2_farm_statistic.gui.GearContainer;
import ru.namibios.la2_farm_statistic.gui.ProfileView;

import java.util.List;

public class GearMapper extends Mapper {

    private GearItem convert(GearContainer gearContainer) {

        String selectedItem = (String) gearContainer
                .getGearName()
                .getSelectedItem();

        if (selectedItem.isEmpty()) {
            return null;
        }

        int enchant = 0;
        String text = gearContainer.getGearEnchant().getText();
        if (!text.isEmpty()) {
            enchant = Integer.parseInt(text);
        }

        GearItem gearItem = new GearItem();
        gearItem.setName(selectedItem);
        gearItem.setEnchant(enchant);

        return gearItem;
    }


    public Gear map(ProfileView profileView) {

        Gear gear = new Gear();

        gear.setHeadAccessories1(convert(profileView.getHeadAccessories1()));
        gear.setHeadAccessories2(convert(profileView.getHeadAccessories2()));
        gear.setHelmet(convert(profileView.getHelmet()));
        gear.setChest(convert(profileView.getChest()));
        gear.setLegs(convert(profileView.getLegs()));
        gear.setGloves(convert(profileView.getGloves()));
        gear.setBoots(convert(profileView.getBoots()));
        gear.setBelt(convert(profileView.getBelt()));
        gear.setCloak(convert(profileView.getCloak()));
        gear.setWeapon(convert(profileView.getWeapon()));
        gear.setSigil(convert(profileView.getSigil()));
        gear.setPendant(convert(profileView.getPendant()));

        gear.setNecklace(convert(profileView.getNecklace()));
        gear.setEarring1(convert(profileView.getEarring1()));
        gear.setEarring2(convert(profileView.getEarring2()));
        gear.setRing1(convert(profileView.getRing1()));
        gear.setRing2(convert(profileView.getRing2()));

        gear.setBrooches(convert(profileView.getBrooches()));

        List<GearContainer> viewJewels = profileView.getJewels();
        for (GearContainer viewJewel : viewJewels) {
            gear.getJewels().add(convert(viewJewel));
        }

        gear.setBraceletTalisman(convert(profileView.getBraceletTalisman()));

        List<GearContainer> viewTalismans = profileView.getTalismans();
        for (GearContainer viewTalisman : viewTalismans) {
            gear.getTalismans().add(convert(viewTalisman));
        }

        gear.setBraceletAgathions(convert(profileView.getBraceletAgathions()));

        List<GearContainer> viewAgathions = profileView.getAgathions();
        for (GearContainer viewAgathion : viewAgathions) {
            gear.getAgathions().add(convert(viewAgathion));
        }

        List<GearContainer> viewDyes = profileView.getDyes();
        for (GearContainer viewDye : viewDyes) {
            gear.getDyes().add(convert(viewDye));
        }

        List<GearContainer> viewDolls = profileView.getDolls();
        for (GearContainer viewDoll : viewDolls) {
            gear.getDolls().add(convert(viewDoll));
        }

        return gear;
    }
}
