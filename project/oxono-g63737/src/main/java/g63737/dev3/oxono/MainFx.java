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
        // Création du modèle de jeu
        Game game = new Game();

        // Création des vues
        //BoardView boardView = new BoardView(game.getSize());

        // Création des boutons avec gestionnaires intégrés
        /*Button undoButton = new Button("Undo");
        Button redoButton = new Button("Redo");
        Button surrenderButton = new Button("Surrender");
        ButtonView buttonView = new ButtonView(undoButton, redoButton, surrenderButton);*/

        // Mise en place du layout principal
        BorderPane root = new BorderPane();
        //root.setCenter(boardView);       // Plateau au centre
        //root.setBottom(buttonView);      // Boutons en bas
        // Messages en haut

        // Configuration de la scène et de la fenêtre
        Scene scene = new Scene(root, 800, 600); // Dimensions de la fenêtre
        stage.setTitle("Oxono Game");
        stage.setScene(scene);
        stage.show();

        // Initialisation des observateurs (si nécessaire)
        /*game.addObserver((observable, arg) -> {
            boardView.updateView();
            messageView.updateMessage(game.getLastAction());
        });*/
        /*boardView.setOnMouseClicked(event -> {
            // Récupère la cellule cliquée
            CellView clickedCell = (CellView) event.getTarget();
            Position position = clickedCell.getPosition();

            // Logique pour déplacer le totem ou insérer un token


            // Met à jour le plateau après l'action
            boardView.updateView(game);
        });*/
        ControllerFx controllerFx = new ControllerFx(game, new GameView(stage, game, game.getSize()));
        controllerFx.start();
    }
}