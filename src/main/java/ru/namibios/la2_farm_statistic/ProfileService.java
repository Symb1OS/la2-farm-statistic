package ru.namibios.la2_farm_statistic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.dto.Profile;
import ru.namibios.la2_farm_statistic.objects.PropertyFile;
import ru.namibios.la2_farm_statistic.utils.JsonUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class ProfileService {

    private static final Logger logger = LoggerFactory.getLogger(ProfileService.class);

    private static final String FILE_CLASSES = "classes";
    private static final String NAME_ACTIVE_PROFILE = "active-profile";
    private static final String DEFAULT_PROFILE_NAME = "default.profile";

    private static final String PROFILE_FORMAT = "%s.profile";
    private static final String PROFILE_EXT = ".profile";

    public Profile loadProfile(String name) throws IOException {
        Profile profile = (Profile) JsonUtils.read(name, Profile.class);
        profile.setPropertyFile(PropertyFile.profileFile(name));

        return profile;
    }

    public Profile loadActiveProfile() throws IOException {
        String activeProfile = Files.readAllLines(Paths.get(NAME_ACTIVE_PROFILE))
                .stream().findFirst().orElse(DEFAULT_PROFILE_NAME);

        if (Files.notExists(Paths.get(activeProfile))) {
            activeProfile = DEFAULT_PROFILE_NAME;
        }

        Profile profile = (Profile) JsonUtils.read(activeProfile, Profile.class);

        profile.setPropertyFile(PropertyFile.profileFile(activeProfile));

        return profile;

    }

    public void saveProfile(Profile profile) {
        try {
            String profileFormat = String.format(PROFILE_FORMAT, profile.getPropertyFile().getName());
            Files.writeString(Paths.get(NAME_ACTIVE_PROFILE), profileFormat);
            JsonUtils.toFile(profileFormat, profile);
        } catch (Exception e) {
            logger.error("e", e);
        }
    }

    public List<String> loadProfiles() {
        return Arrays.stream(Objects.requireNonNull(new File(System.getProperty("user.dir")).listFiles()))
                .map(File::getName)
                .filter(s -> s.endsWith(PROFILE_EXT))
                .map(s -> s.substring(0, s.indexOf(".")))
                .collect(Collectors.toList());
    }

    public List<String> loadClasses() {
        try {
            return Files.readAllLines(Paths.get(FILE_CLASSES));
        } catch (IOException e) {
            logger.error("", e);
        }
        return null;
    }

    public void removeProfile(Profile profile) {
        try {
            Files.deleteIfExists(Paths.get(profile.getPropertyFile().getFullname()));
        } catch (IOException e) {
            logger.error("", e);
        }
    }
}
