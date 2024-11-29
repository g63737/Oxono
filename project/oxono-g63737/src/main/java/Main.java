import Model.Game;
import Controller.Controller;
import View.OxonoView;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        OxonoView view = new OxonoView(game);
        Controller controller = new Controller(view, game);
        controller.start();
    }

}
