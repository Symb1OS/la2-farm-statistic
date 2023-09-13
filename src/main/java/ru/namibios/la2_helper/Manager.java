package ru.namibios.la2_helper;

import lombok.Getter;

@Getter
public class Manager {

    Gui gui;

    Result result;

    private final Service service;

    public Manager() {
        this.gui = new Gui(this);
        this.result = new Result(this);
        this.service = new Service(this);
    }

    public void initGui() {
        gui.init();
    }

    public void initResult() {
        Screen screen = service.makeScreen();
        result.initResult(screen);
    }

}
