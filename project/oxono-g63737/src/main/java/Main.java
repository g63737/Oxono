import Model.Game;
import Controller.Controller;
import View.OxonoConsoleView;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        OxonoConsoleView view = new OxonoConsoleView(game);
        Controller controller = new Controller(view, game);
        controller.start();
    }

}
