package ru.namibios.la2_farm_statistic;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathLoader {

    private static final String PROFILES = "profiles";

    private static final String FARM = "farm";
    private static final String RESOURCES = "resources";

    private static final String ACTIVE_PROFILE_NAME = "active-profile";
    private static final String DEFAULT_PROFILE_NAME = "default.profile";
    private static final String PROFILE_FORMAT = "%s.profile";
    public static final String PROFILE_EXT = ".profile";

    private static final String FARM_JSON = "farm.json";
    private static final String FARM_CSV = "farm.csv";

    private static final String FILE_CLASSES = "classes";

    private static final String FILE_LOCATIONS = "locations";

    private static final String FILE_CONFIG = "config.json";

    private static final String FORMAT_LOOT = "%s__%s__%s.jpg";

    private static final String GEAR = "gear";

    public static String lootPath(String profile, String location, Long timer, String date){
        return Paths.get(FARM, profile, String.format(FORMAT_LOOT, location, timer, date)).toString();
    }

    public static String jsonFarmPath(String profile){
        return Paths.get(FARM, profile, FARM_JSON).toString();
    }

    public static String csvFarmPath(String profile){
        return Paths.get(FARM, profile, FARM_CSV).toString();
    }

    public static Path activeProfile() {
        return Paths.get(PROFILES, ACTIVE_PROFILE_NAME);
    }

    public static Path pathDefaultProfile() {
        return Paths.get(PROFILES, DEFAULT_PROFILE_NAME);
    }

    public static Path profile(String name) {
        return Paths.get(PROFILES, String.format(PROFILE_FORMAT, name));
    }

    public static String profilesDir() {
        return Paths.get(PROFILES).toString();
    }

    public static Path profileDir(String name) {
        return Paths.get(RESOURCES, name);
    }

    public static Path classes() {
        return Paths.get(RESOURCES, FILE_CLASSES);
    }

    public static Path locations() {
        return Paths.get(RESOURCES, FILE_LOCATIONS);
    }

    public static Path gear(String name) {
        return Paths.get(RESOURCES, GEAR,  name);
    }

    public static Path statsJPG() {
        return Paths.get(RESOURCES, "stat.jpg");
    }

    public static Path config() {
        return Paths.get(FILE_CONFIG);
    }

}