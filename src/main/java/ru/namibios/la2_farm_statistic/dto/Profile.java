package ru.namibios.la2_farm_statistic.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Profile {

    private static final String DEFAULT = "default";

    @JsonIgnore
    private String propertyFileName;

    private String profession;
    private Integer lvl;

    private Integer pAtk;
    private Integer mAtk;
    private Integer pDef;
    private Integer mDef;

    private Integer strength;
    private Integer dexterity;
    private Integer intelligence;
    private Integer constitution;
    private Integer wit;
    private Integer mental;

    private Gear gear;

    @JsonIgnore
    public boolean isDefault() {
        return propertyFileName.equals(DEFAULT);
    }

}