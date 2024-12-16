package g63737.dev3.oxono;

import g63737.dev3.oxono.Controller.ControllerFx;
import g63737.dev3.oxono.Model.Game;
import g63737.dev3.oxono.Model.Position;
import g63737.dev3.oxono.View.BoardView;
import g63737.dev3.oxono.View.ButtonView;
import g63737.dev3.oxono.View.CellView;
import g63737.dev3.oxono.View.GameView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class MainFx extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Game game = new Game();


        BorderPane root = new BorderPane();

        Scene scene = new Scene(root, 800, 600);
        stage.setTitle("Oxono Game");
        stage.setScene(scene);
        stage.show();

        ControllerFx controllerFx = new ControllerFx(game, new GameView(stage, game, game.getSize()));
        controllerFx.start();
    }
}