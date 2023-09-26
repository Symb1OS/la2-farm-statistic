package ru.namibios.la2_farm_statistic;

import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.dto.Profile;
import ru.namibios.la2_farm_statistic.gui.*;
import ru.namibios.la2_farm_statistic.objects.Screen;

import javax.swing.*;
import java.io.IOException;

@Getter
public class Manager {

    private static final Logger logger = LoggerFactory.getLogger(Manager.class);

    public Gui gui;

    public ConfigView configView;

    public ResultView resultView;

    public ScreenView screenView;

    public final ProfileView profileView;

    public final CompareView compareView;

    private final TaskService taskService;

    private final ProfileService profileService;

    private final ScreenService screenService;

    private final ExportService exportService;

    public Manager() {
        this.gui = new Gui(this);
        this.resultView = new ResultView(this);
        this.profileView = new ProfileView(this);
        this.configView = new ConfigView(this);
        this.screenView = new ScreenView(this);
        this.compareView = new CompareView(this);

        this.taskService = new TaskService(this);
        this.profileService = new ProfileService();
        this.screenService = new ScreenService();
        this.exportService = new ExportService();
    }

    public void initGui() {
        gui.init();
    }

    public void updateGui() {
        gui.update();
    }

    public void initResult() {
        Screen screen = screenService.makeScreen();
        resultView.initResult(screen);
    }

    public void initProfile() {
        profileView.init(null);
    }

    public void initConfig() {configView.initConfig();}

    public void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(null, message, "Warning", JOptionPane.ERROR_MESSAGE);
    }

    public void showInfoDialog(String message) {
        JOptionPane.showMessageDialog(null, message, "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    public void editProfile(Profile profile) {
        profileView.init(profile);
    }

    public void showScreen() {
        screenView.show();
    }

    public void showCompare() {
        compareView.show();
    }

    public void updateConfig() {
        Config.instance().saveConfigFile();
    }

    public void updateProfile(String selectedItem) {
        logger.info("Load profile: {}", selectedItem);
        Profile profile;
        try {
            profile = profileService.loadProfile(selectedItem);
            Config.instance().setProfile(profile);
        } catch (IOException io) {
            logger.error("", io);
        }
    }

}