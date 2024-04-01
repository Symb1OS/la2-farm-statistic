package ru.namibios.la2_farm_statistic.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GearItem {

    private String name;

    private Integer enchant;

}