package ru.namibios.la2_farm_statistic.gui;

import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_farm_statistic.Config;
import ru.namibios.la2_farm_statistic.Manager;
import ru.namibios.la2_farm_statistic.utils.Browser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.IOException;

@Getter
public class Gui {

    private static final Logger logger = LoggerFactory.getLogger(Gui.class);

    private final Manager manager;

    private JLabel profile;
    private JComboBox<String> profileCb;

    public JLabel timeField;

    public Gui(Manager manager) {
        this.manager = manager;
    }

    public void update(){
        profileCb.removeAllItems();

        String name = Config.instance().getProfile().getPropertyFileName();

        manager.getProfileService().loadProfiles()
                .forEach(profileCb::addItem);

        profileCb.setSelectedItem(name);

    }

    public void init() {

        JFrame frame = new JFrame();

        Font timesRoman = new Font("TimesRoman", Font.BOLD, 22);

        Container contentPane = frame.getContentPane();

        contentPane.setLayout(new GridLayout(3,1));

        profileCb = new JComboBox<>();
        profileCb.addActionListener(e -> {
            String item = (String) profileCb.getSelectedItem();
            if (item != null) {
                manager.updateProfile(item);
            }
        });

        JLabel professionNameLabel = new JLabel("Profile: ");

        profile = new JLabel(Config.instance().getProfile().getPropertyFileName());
        profile.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel timeLabel = new JLabel("Timer: ");
        timeField = new JLabel(String.valueOf(Config.instance().getConfigFile().getTimer()));
        timeField.setFont(timesRoman);
        timeField.setHorizontalAlignment(SwingConstants.CENTER);

        contentPane.add(professionNameLabel);
        contentPane.add(profileCb);

        contentPane.add(timeLabel);
        contentPane.add(timeField);

        JMenuBar menuBar = new JMenuBar();

        JMenu preference = new JMenu("Preference");

        JMenuItem config = new JMenuItem("Config");
        config.addActionListener(e -> {
            logger.info("Edit config");
            manager.initConfig();
        });

        JMenuItem editProfile = new JMenuItem("Edit profile");
        editProfile.addActionListener(e -> {
            logger.info("Edit current profile");
            manager.editProfile(Config.instance().getProfile());
        });

        JMenuItem createProfile = new JMenuItem("Create new profile");
        createProfile.addActionListener(e -> {
            logger.info("Create new profile");
            manager.initProfile();
        });

        preference.add(config);
        preference.add(createProfile);
        preference.add(editProfile);
        menuBar.add(preference);

        JMenu visualization = new JMenu("Visualization");

        JMenuItem csv = new JMenuItem("Export to csv");
        csv.addActionListener(e -> {
            try {
                manager.getExportService().saveCsv();
                manager.showInfoDialog(
                        "csv successful exported: resources/"
                        + Config.instance().getProfile().getPropertyFileName()
                        + "/farm.csv");
            } catch (IOException io) {
                logger.error("", io);
                manager.showErrorDialog("No data");
            }
        });

        JMenuItem dataWrapper = new JMenuItem("Datawrapper");
        dataWrapper.addActionListener(e -> {
            Browser.openWebpage("https://app.datawrapper.de");
        });

        visualization.add(csv);
        visualization.add(dataWrapper);

        menuBar.add(visualization);

        frame.setJMenuBar(menuBar);

        JButton startBtn = new JButton("Start");
        ActionListener start = new StartAction(manager);
        startBtn.addActionListener(start);

        JButton stopBtn = new JButton("Stop");
        ActionListener stop = new StopAction(manager);
        stopBtn.addActionListener(stop);

        Container buttons = new Container();
        buttons.setLayout(new FlowLayout());
        buttons.add(startBtn);
        buttons.add(stopBtn);

        contentPane.add(startBtn);
        contentPane.add(stopBtn);

        update();

        frame.setBounds(new Rectangle(10,800,300,150));

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setAlwaysOnTop(true);
        frame.setResizable(false);
        frame.setVisible(true);
    }

}