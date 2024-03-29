package ru.namibios.la2_farm_statistic.dto;

import lombok.Data;

@Data
public class GearItem {

    private GearType type;

    private String name;

    private Integer enchant;

}