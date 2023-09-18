package ru.namibios.la2_farm_statistic;

import java.nio.file.Paths;

public class PathLoader {

    private static final String RESOURCES = "resources";

    private static final String FARM_JSON = "farm.json";
    private static final String FARM_CSV = "farm.csv";

    private static final String FORMAT_LOOT = "%s__%s__%s.jpg";
    public static String lootPath(String profile, String location, Long timer, String date){
        return Paths.get(RESOURCES, profile, String.format(FORMAT_LOOT, location, timer, date)).toString();
    }

    public static String jsonFarmPath(String profile){
        return Paths.get(RESOURCES, profile, FARM_JSON).toString();
    }

    public static String csvFarmPath(String profile){
        return Paths.get(RESOURCES, profile, FARM_CSV).toString();
    }

}