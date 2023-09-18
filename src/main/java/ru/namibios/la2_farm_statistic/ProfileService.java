package ru.namibios.la2_farm_statistic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.dto.Profile;
import ru.namibios.la2_farm_statistic.objects.PropertyFile;
import ru.namibios.la2_farm_statistic.utils.JsonUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class ProfileService {

    private static final Logger logger = LoggerFactory.getLogger(ProfileService.class);

    public Profile loadProfile(String name) throws IOException {
        Profile profile = (Profile) JsonUtils.read(name, Profile.class);
        profile.setPropertyFile(PropertyFile.profileFile(name));

        return profile;
    }

    public Profile loadActiveProfile() throws IOException {

        String defProfile = PathLoader.pathDefaultProfile().toString();
        String activeProfile = Files.readAllLines(PathLoader.activeProfile())
                .stream().findFirst().orElse(defProfile);

        if (Files.notExists(Paths.get(activeProfile))) {
            activeProfile = defProfile;
        }

        Profile profile = (Profile) JsonUtils.read(activeProfile, Profile.class);

        profile.setPropertyFile(PropertyFile.profileFile(activeProfile));

        return profile;

    }

    public void saveProfile(Profile profile) {
        try {
            Path profileFormat = PathLoader.profile(profile.getPropertyFile().getName());
            Files.writeString(PathLoader.activeProfile(), profileFormat.toString());
            JsonUtils.toFile(profileFormat.toString(), profile);
        } catch (Exception e) {
            logger.error("e", e);
        }
    }

    public List<String> loadProfiles() {
        return Arrays.stream(Objects.requireNonNull(new File(PathLoader.profilesDir()).listFiles()))
                .map(File::getName)
                .filter(s -> s.endsWith(PathLoader.PROFILE_EXT))
                .map(s -> s.substring(0, s.indexOf(".")))
                .collect(Collectors.toList());
    }

    public List<String> loadClasses() {
        try {
            return Files.readAllLines(PathLoader.classes());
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