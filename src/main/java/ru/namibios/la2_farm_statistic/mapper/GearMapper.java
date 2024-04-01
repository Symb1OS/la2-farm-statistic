package ru.namibios.la2_farm_statistic.mapper;

import ru.namibios.la2_farm_statistic.dto.Gear;
import ru.namibios.la2_farm_statistic.dto.GearItem;
import ru.namibios.la2_farm_statistic.gui.GearContainer;
import ru.namibios.la2_farm_statistic.gui.ProfileView;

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
        gear.setJewel1(convert(profileView.getJewel1()));
        gear.setJewel2(convert(profileView.getJewel2()));
        gear.setJewel3(convert(profileView.getJewel3()));
        gear.setJewel4(convert(profileView.getJewel4()));
        gear.setJewel5(convert(profileView.getJewel5()));
        gear.setJewel6(convert(profileView.getJewel6()));

        gear.setBraceletTalisman(convert(profileView.getBraceletTalisman()));
        gear.setTalisman1(convert(profileView.getTalisman1()));
        gear.setTalisman2(convert(profileView.getTalisman2()));
        gear.setTalisman3(convert(profileView.getTalisman3()));
        gear.setTalisman4(convert(profileView.getTalisman4()));
        gear.setTalisman5(convert(profileView.getTalisman5()));
        gear.setTalisman6(convert(profileView.getTalisman6()));

        gear.setBraceletAgathions(convert(profileView.getBraceletAgathions()));
        gear.setAgathion1(convert(profileView.getAgathion1()));
        gear.setAgathion2(convert(profileView.getAgathion2()));
        gear.setAgathion3(convert(profileView.getAgathion3()));
        gear.setAgathion4(convert(profileView.getAgathion4()));
        gear.setAgathion5(convert(profileView.getAgathion5()));

        gear.setDye1(convert(profileView.getDye1()));
        gear.setDye2(convert(profileView.getDye2()));
        gear.setDye3(convert(profileView.getDye3()));
        gear.setDye4(convert(profileView.getDye4()));

        gear.setDoll1(convert(profileView.getDoll1()));
        gear.setDoll2(convert(profileView.getDoll2()));
        gear.setDoll3(convert(profileView.getDoll3()));
        gear.setDoll4(convert(profileView.getDoll4()));
        gear.setDoll5(convert(profileView.getDoll5()));
        gear.setDoll6(convert(profileView.getDoll6()));
        gear.setDoll7(convert(profileView.getDoll7()));
        gear.setDoll8(convert(profileView.getDoll8()));

        return gear;
    }
}
