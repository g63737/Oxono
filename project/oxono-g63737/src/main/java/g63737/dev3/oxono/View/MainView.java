package g63737.dev3.oxono.View;

import g63737.dev3.oxono.Model.Game;
import g63737.dev3.oxono.Model.GameState;
import g63737.dev3.oxono.Model.Position;
import g63737.dev3.oxono.Util.Observer;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.scene.control.Button;

public class MainView implements Observer {

    private Game game;
    private BoardView boardView;
    private ButtonView buttonView;

    private CellView cellView;

    public MainView(Stage primaryStage, Game game) {
        this.game = game;

        // Initialiser les composants
        boardView = new BoardView(game);

        Button undoButton = new Button("Undo");
        Button redoButton = new Button("Redo");
        Button surrenderButton = new Button("Surrender");
        buttonView = new ButtonView(undoButton, redoButton, surrenderButton);

        //permet de créer l'action
        this.buttonView.setUndoAction(e -> undoHelper());

        // Création du layout principal
        BorderPane root = new BorderPane();
        root.setCenter(boardView); // Plateau de jeu au centre
        root.setBottom(buttonView); // Boutons en bas


        // Création de la scène
        Scene scene = new Scene(root, 600, 600);
        primaryStage.setTitle("Oxono Game");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    //methode qui permet de faire
    private void undoHelper() {
        GameState state = this.game.getGameState();
        if (state == GameState.Move) {
            this.game.undoMoveTotem();
        } else if (state == GameState.Insert) {
            this.game.undoInsertToken();
        }
    }


    @Override
    public void update(Game game) {
        for (int i = 0; i < game.getSize(); i++) {
            for (int j = 0; j < game.getSize(); j++) {
                cellView = new CellView(i, j);
                cellView.update(game.getPawnAt(new Position(i, j)));
            }

        }
    }
}