package g63737.dev3.oxono;

import g63737.dev3.oxono.Model.Game;
import g63737.dev3.oxono.Controller.Controller;
import g63737.dev3.oxono.View.OxonoConsoleView;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        OxonoConsoleView view = new OxonoConsoleView(game);
        Controller controller = new Controller(view, game);
        controller.start();
    }

}
