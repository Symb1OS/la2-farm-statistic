package ru.namibios.la2_helper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Screen {

    private static final Logger logger = LoggerFactory.getLogger(Screen.class);

    public static final Color WHITE = new Color(120, 120, 120);
    public static final Color LIGHT_GRAY = new Color(100, 100, 100);
    public static final Color GRAY = new Color(40, 40, 40);

    private BufferedImage screenShot;

    public Screen(String filename) throws IOException {
        this.screenShot = ImageIO.read(new File(filename));
        makeGray();
    }

    public Screen(String filename, boolean isGray) throws IOException {
        this.screenShot = ImageIO.read(new File(filename));
        if (isGray) {
            makeGray();
        }
    }

    public Screen(String filename, Rectangle zone) throws IOException {
        this.screenShot = ImageIO.read(new File(filename));
        this.screenShot = getScreenZone(zone);
        makeGray();
    }

    public Screen(String filename, Rectangle zone, boolean isGray) throws IOException {
        this.screenShot = ImageIO.read(new File(filename));
        this.screenShot = getScreenZone(zone);
        if (isGray) {
            makeGray();
        }
    }

    public Screen(Rectangle zone, boolean gray)  {
        try {
            Robot robot = new Robot();
            screenShot = robot.createScreenCapture(zone);
            if (gray) makeGray();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public Screen(Rectangle zone) throws AWTException {
        Robot robot = new Robot();
        screenShot = robot.createScreenCapture(zone);
        makeGray();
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

    private void makeGray() {
        for (int x = 0; x < screenShot.getWidth(); ++x)
            for (int y = 0; y < screenShot.getHeight(); ++y) {
                int rgb = screenShot.getRGB(x, y);
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = (rgb & 0xFF);

                int grayLevel = (r + g + b) / 3;
                int gray = (grayLevel << 16) + (grayLevel << 8) + grayLevel;
                screenShot.setRGB(x, y, gray);
            }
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

    public void saveImage(String folder, Long time, String location, String zone) {

        try {

            String pattern = String.format("%s_%s_%s_%s.jpg",  Utils.replaceSpace(location), time/1000/60, DateUtils.getYYYY_MM_DD_HH_MM_SS_S(), zone);
            String filename = Config.instance().getResources() + folder + "/" +pattern;
            File file = new File(filename);
            file.mkdirs();

            ImageIO.write(screenShot, "jpg", file);

        } catch (IOException e) {
            logger.error("Exception " + e);
        }
    }

    public void saveImageLoot(String folder, Long time, String location, String zone, String adena, String exp, String lCoin) {

        try {

            String format = "adena_%s__exp_%s__lcoin_%s__%s__%s__%s.jpg";
            String pattern = String.format(format,  adena, exp, lCoin, Utils.replaceSpace(location), time/1000/60, DateUtils.getYYYY_MM_DD_HH_MM_SS_S(), zone);
            String filename = Config.instance().getResources() + folder + "/" +pattern;
            File file = new File(filename);
            file.mkdirs();

            ImageIO.write(screenShot, "jpg", file);

        } catch (IOException e) {
            logger.error("Exception " + e);
        }
    }

}