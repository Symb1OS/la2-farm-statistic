package ru.namibios.la2_farm_statistic.gui;

import ru.namibios.la2_farm_statistic.Config;

public class MessageDialog {

    public static final String ENTER_PROFILE_NAME = "Enter profile name";

    public static final String NO_DATA = "No data for export";

    public static final String EXPORT_CSV = "csv successful exported: resources/%s/farm.csv";

    public static String exportCsv() {
        return String.format(EXPORT_CSV, Config.instance().getProfile().getPropertyFileName());
    }

}