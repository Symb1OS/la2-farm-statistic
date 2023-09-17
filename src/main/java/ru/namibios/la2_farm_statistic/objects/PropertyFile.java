package ru.namibios.la2_farm_statistic.objects;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PropertyFile {

    private String name;
    private String ext;

    public String getFullname() {
        return String.format("%s.%s", name, ext);
    }

    public static PropertyFile profileFile(String name) {
        name = name.replaceAll(".profile", "");
        return new PropertyFile(name, "profile");
    }

}
