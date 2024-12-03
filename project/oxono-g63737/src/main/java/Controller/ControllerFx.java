package Controller;

import Model.Game;
import View.MainView;

public class ControllerFx {
    private Game game;
    private MainView view;

    public ControllerFx(Game game, MainView view) {
        this.game = game;
        this.view = view;
        this.game.registered(view);
    }
}
