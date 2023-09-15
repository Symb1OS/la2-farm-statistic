package ru.namibios.la2_helper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_helper.objects.Screen;

public class ScreenService {

    private static final Logger logger = LoggerFactory.getLogger(ScreenService.class);

    public Screen makeScreen() {
        Screen screen = new Screen(Config.instance().getFullScreen());
        screen.toZone(Config.instance().getZone());
        return screen;
    }

}
