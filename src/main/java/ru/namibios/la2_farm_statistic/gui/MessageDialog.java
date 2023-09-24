package ru.namibios.la2_farm_statistic.gui;

import ru.namibios.la2_farm_statistic.Config;
import ru.namibios.la2_farm_statistic.PathLoader;

public class MessageDialog {

    public static final String ENTER_PROFILE_NAME = "Enter profile name";

    public static final String NO_DATA = "No data for export";

    public static final String EXPORT_CSV = "csv successful exported: %s";

    public static final String EMPTY_LOCATION = "Empty location";

    public static String exportCsv() {
        return String.format(EXPORT_CSV, PathLoader.csvFarmPath(Config.instance().getProfile().getPropertyFileName()));
    }

}