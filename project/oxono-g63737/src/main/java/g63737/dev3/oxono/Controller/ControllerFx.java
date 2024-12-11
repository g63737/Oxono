package g63737.dev3.oxono.Controller;

import g63737.dev3.oxono.Model.Game;
import g63737.dev3.oxono.Util.Observable;
import g63737.dev3.oxono.View.MainView;

public class ControllerFx {
    private Game game;
    private MainView view;

    public ControllerFx(Game game, MainView view) {
        this.game = game;
        this.view = view;
        this.game.registered(view);
    }

    public void start() {
        game.notifyObservers();
    }


}
