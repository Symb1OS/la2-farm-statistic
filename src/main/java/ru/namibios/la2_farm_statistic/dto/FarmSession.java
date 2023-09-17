package ru.namibios.la2_farm_statistic.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@NoArgsConstructor
public class FarmSession {

    private Profile profile;

    private Loot loot;

    public FarmSession(Profile profile, Loot loot) {
        this.profile = profile;
        this.loot = loot;
    }

}