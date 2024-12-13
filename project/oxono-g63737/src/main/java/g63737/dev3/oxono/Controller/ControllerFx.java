package g63737.dev3.oxono.Controller;

import g63737.dev3.oxono.Model.Game;
import g63737.dev3.oxono.View.GameView;

public class ControllerFx {
    private Game game;
    private GameView gameView;

    public ControllerFx(Game game, GameView gameView) {
        this.game = game;
        this.gameView = gameView;
        this.game.registered(gameView);
    }

    public void startGame(){

    }

    public void start() {
        game.notifyObservers();
    }


}
