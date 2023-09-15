package ru.namibios.la2_helper.dto;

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

    @JsonIgnore
    private String profileName;

    private String profession;
    private Integer lvl;
    private Integer pAtk;
    private Integer mAtk;
    private Integer pDef;
    private Integer mDef;

}