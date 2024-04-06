package ru.namibios.la2_farm_statistic.dto;

import lombok.Data;

import java.util.LinkedList;
import java.util.List;

@Data
public class Gear {

    private GearItem headAccessories1;
    private GearItem headAccessories2;
    private GearItem helmet;
    private GearItem chest;
    private GearItem legs;
    private GearItem gloves;
    private GearItem boots;
    private GearItem belt;
    private GearItem cloak;
    private GearItem weapon;
    private GearItem sigil;
    private GearItem pendant;

    private GearItem necklace;
    private GearItem earring1;
    private GearItem earring2;
    private GearItem ring1;
    private GearItem ring2;

    private GearItem brooches;
    private List<GearItem> jewels = new LinkedList<>();

    private GearItem braceletTalisman;

    private List<GearItem> talismans = new LinkedList<>();

    private GearItem braceletAgathions;

    private List<GearItem> agathions = new LinkedList<>();

    private List<GearItem> dyes = new LinkedList<>();


    private List<GearItem> dolls = new LinkedList<>();

}