package ru.namibios.la2_farm_statistic.gui;

import ru.namibios.la2_farm_statistic.Config;

public class MessageDialog {

    public static final String ENTER_PROFILE_NAME = "Enter profile name";

    public static final String NO_DATA = "No data for export";

    public static final String EXPORT_CSV = "csv successful exported: resources/"
            + Config.instance().getProfile().getPropertyFileName()
            + "/farm.csv";

}