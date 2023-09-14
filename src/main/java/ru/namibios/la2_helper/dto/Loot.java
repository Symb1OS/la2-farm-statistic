package ru.namibios.la2_helper.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Loot {

    private String location;
    private Long exp;
    private Long adena;
    private Long lCoin;

}