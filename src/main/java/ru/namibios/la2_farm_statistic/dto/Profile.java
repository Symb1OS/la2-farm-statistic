package ru.namibios.la2_farm_statistic.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import ru.namibios.la2_farm_statistic.objects.PropertyFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Profile {

    private static final String DEFAULT = "default";

    @JsonIgnore
    private PropertyFile propertyFile;

    private String profession;
    private Integer lvl;
    private Integer pAtk;
    private Integer mAtk;
    private Integer pDef;
    private Integer mDef;

    @JsonIgnore
    public boolean isDefault() {
        return propertyFile.getName().equals(DEFAULT);
    }

}