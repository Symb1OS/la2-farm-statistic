package ru.namibios.la2_helper;

import lombok.Getter;

@Getter
public class Manager {

    Gui gui;

    Result result;

    private Service service;

    public Manager() {
        this.gui = new Gui(this);
        this.result = new Result(this);
        this.service = new Service(this);
    }

    public void initGui() {
        gui.init();
    }

    public void initResult() {
        Screen screen = new Screen(Config.instance().getFullScreen(), false);
        screen.toZone(Config.instance().getZone());
        result.initResult(screen);
    }

}
