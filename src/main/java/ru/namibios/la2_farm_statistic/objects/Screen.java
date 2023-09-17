package ru.namibios.la2_farm_statistic.objects;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Screen {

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

    public Screen(BufferedImage screenShot){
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

}