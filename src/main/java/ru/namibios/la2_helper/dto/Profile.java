package ru.namibios.la2_helper.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Profile {

    private String profileName;

    private String profession;
    private Integer lvl;
    private Integer pAtk;
    private Integer mAtk;
    private Integer pDef;
    private Integer mDef;

}