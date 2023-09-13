package ru.namibios.la2_helper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.namibios.la2_helper.utils.DateUtils;
import ru.namibios.la2_helper.utils.StringUtils;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Screen {

    private static final Logger logger = LoggerFactory.getLogger(Screen.class);

    private BufferedImage screenShot;

    public Screen(String filename) throws IOException {
        this.screenShot = ImageIO.read(new File(filename));
    }

    public Screen(String filename, Rectangle zone) throws IOException {
        this.screenShot = ImageIO.read(new File(filename));
        this.screenShot = getScreenZone(zone);
    }

    public Screen(Rectangle zone)  {
        try {
            Robot robot = new Robot();
            screenShot = robot.createScreenCapture(zone);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public Screen(BufferedImage screenShot) throws AWTException {
        this.screenShot = screenShot;
    }

    public void toZone(Rectangle zone) {
        this.screenShot = screenShot.getSubimage(zone.x, zone.y, zone.width, zone.height);
    }

    public BufferedImage getScreenZone(Rectangle zone) {
        return screenShot.getSubimage(zone.x, zone.y, zone.width, zone.height);
    }

    public BufferedImage getScreenShot() {
        return screenShot;
    }

    public void saveImage(String folder, String name) {
        try {
            String filename = Config.instance().getResources() + folder + "/" + name;
            File file = new File(filename);
            file.mkdirs();

            ImageIO.write(screenShot, "jpg", file);

        } catch (IOException e) {
            logger.error("Exception " + e);
        }
    }

}