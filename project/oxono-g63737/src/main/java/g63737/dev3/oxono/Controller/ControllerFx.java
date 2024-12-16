package g63737.dev3.oxono.Controller;

import g63737.dev3.oxono.Model.*;
import g63737.dev3.oxono.Util.Observer;
import g63737.dev3.oxono.View.CellView;
import g63737.dev3.oxono.View.GameView;
import javafx.scene.control.Alert;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

public class ControllerFx implements Observer {
    private Game game;
    private GameView gameView;
    private boolean gameOver; // Nouveau drapeau pour arrêter la partie

    public ControllerFx(Game game, GameView gameView) {
        this.game = game;
        this.gameView = gameView;
        this.game.registered(this);
        this.gameOver = false;
        for (int i = 0; i < game.getSize(); i++) {
            for (int j = 0; j < game.getSize(); j++) {
                gameView.getCellAt(i, j).setOnMouseClicked(this::click);
            }
        }
    }

    public void startGame() {
        game.notifyObservers();
    }

    public void start() {
        game.notifyObservers();
    }

    public void click(MouseEvent event) {
        if (gameOver) {
            System.out.println("La partie est terminée ! Aucune autre action n'est possible.");
            return; // Arrête les clics si la partie est finie
        }
        gameView.clearHighlight();

        CellView cellView = (CellView) event.getSource();
        int row = GridPane.getRowIndex(cellView);
        int col = GridPane.getColumnIndex(cellView);
        Pawn pawn = game.getPawnAt(new Position(row, col));

        if (game.getGameState() == GameState.Move) {
            if (this.game.getToInsert() == null && pawn instanceof Totem totem) {
                game.setToInsert(pawn.getSymbol());
                gameView.highlightCellMoveTotem(totem);
                System.out.println("Totem choisi : " + game.getToInsert());

            } else if (this.game.getToInsert() != null && pawn == null) {
                Totem chosen = game.findTotem(game.getToInsert().toString());
                if (chosen != null) {
                    game.move(chosen, row, col);
                    System.out.println("Totem : " + chosen + " déplacé en " + row + ", " + col);
                }
            }
        } else if (game.getGameState() == GameState.Insert) {
            if (game.insert(game.getToInsert(), row, col)) {
                System.out.println("Insertion réussie de " + game.getToInsert() + " en " + row + ", " + col);
                game.computerTurn(); // Action de l'adversaire après insertion
            }
        }

        // Vérifie les conditions de victoire après chaque action
        if (game.winRow(row) || game.winCol(col)) {
            endGame();
        }
        if(game.getGameState() == GameState.Surrender){
            game.surrender();
            endGame();
        }
        if(game.getGameState() == GameState.Draw){
            game.draw();
            showDrawMessage();
            endGame();
        }
    }

    private void handleMove(int row, int col) {
        Totem chosenTotem = game.findTotem(game.getToInsert().toString());
        if (chosenTotem != null) {
            boolean moveSuccessful = game.move(chosenTotem, row, col);
            if (moveSuccessful) {
                System.out.println("Totem déplacé avec succès en " + row + ", " + col);
                game.setToInsert(null); // Réinitialise après un déplacement
            } else {
                System.out.println("Déplacement impossible !");
            }
            game.notifyObservers();
        }
    }


    private void endGame() {
        gameOver = true; // Active le drapeau pour désactiver les clics
        System.out.println("Victoire détectée ! Le jeu est terminé.");
        showWinMessage();
    }

    private void showWinMessage() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Partie Terminée");
        alert.setHeaderText("Victoire !");
        alert.setContentText(game.getPlayer() + " a gagné la partie !");
        alert.showAndWait();
    }
    private void showDrawMessage() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Partie Terminée");
        alert.setHeaderText("Égalité !");
        alert.setContentText("La partie est terminée sur un score nul. Aucun joueur n'a gagné.");
        alert.showAndWait();
    }

    @Override
    public void update(Game game) {
        gameView.update(game);
    }
}
