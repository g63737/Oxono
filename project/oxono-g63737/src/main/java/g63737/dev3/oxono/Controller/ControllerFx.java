package g63737.dev3.oxono.Controller;

import g63737.dev3.oxono.Model.Game;
import g63737.dev3.oxono.View.GameView;

public class ControllerFx {
    private Game game;
    private GameView view;

    public ControllerFx(Game game, GameView view) {
        this.game = game;
        this.view = view;
        this.game.registered(view);
    }

    public void start() {
        game.notifyObservers();
    }


}
