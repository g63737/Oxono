package g63737.dev3.oxono.View;
import g63737.dev3.oxono.Model.Game;
import g63737.dev3.oxono.Model.GameState;
import g63737.dev3.oxono.Util.Observer;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;

public class GameView extends HBox implements Observer {

    private Game game;
    private BoardView boardView;
    private ButtonView buttonView;
    private ContextView contextView;

    public GameView(Stage primaryStage, Game game, int size) {
        this.game = game;


        // Initialiser les composants
        boardView = new BoardView(size);

        /*Button undoButton = new Button("Undo");
        Button redoButton = new Button("Redo");
        Button surrenderButton = new Button("Surrender");*/
        buttonView = new ButtonView();
        contextView = new ContextView();

        //permet de créer l'action
        this.buttonView.setUndoAction(e -> undo());
        this.buttonView.setRedoAction(e -> redo());
        this.buttonView.setSurrenderAction(e -> surrender());

        this.getChildren().addAll(buttonView, boardView, contextView);

        // Création du layout principal
        BorderPane root = new BorderPane();
        root.setCenter(boardView); // Plateau de jeu au centre
        root.setBottom(buttonView); // Boutons en bas
        root.setTop(contextView);

        // Création de la scène
        Scene scene = new Scene(root, 600, 600);
        primaryStage.setTitle("Oxono Game");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    //methode qui permet de faire
    private void undo() {
        GameState state = this.game.getGameState();
        if (state == GameState.Move) {
            this.game.undoMoveTotem();
        } else if (state == GameState.Insert) {
            this.game.undoInsertToken();
        }
    }

    private void redo() {
        GameState state = this.game.getGameState();
        if (state == GameState.Move) {
            this.game.redoMoveTotem();
        } else if (state == GameState.Insert) {
            this.game.redoInsertToken();
        }
    }

    private void surrender() {

    }

    public CellView getCellAt(int row, int col) {
        return this.boardView.getCellAt(row, col);
    }

    @Override
    public void update(Game game) {
        boardView.updateView(game);
        contextView.updateView(game);
    }

}