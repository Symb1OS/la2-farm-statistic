package ru.namibios.la2_helper;

import lombok.Getter;
import ru.namibios.la2_helper.gui.Gui;
import ru.namibios.la2_helper.gui.Result;
import ru.namibios.la2_helper.objects.Screen;

@Getter
public class Manager {

    public Gui gui;

    public Result result;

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
