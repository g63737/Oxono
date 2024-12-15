package g63737.dev3.oxono.Controller;

import g63737.dev3.oxono.Model.*;
import g63737.dev3.oxono.Util.Observer;
import g63737.dev3.oxono.View.CellView;
import g63737.dev3.oxono.View.GameView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

public class ControllerFx implements Observer {
    private Game game;
    private GameView gameView;


    public ControllerFx(Game game, GameView gameView) {
        this.game = game;
        this.gameView = gameView;
        this.game.registered(this);
        for (int i = 0; i < game.getSize(); i++) {
            for (int j = 0; j < game.getSize(); j++) {
                gameView.getCellAt(i, j).setOnMouseClicked(this::click);
            }
        }
    }

    public void startGame() {


    }

    public void start() {
        game.notifyObservers();
    }

    public void click(MouseEvent event) {
        CellView cellView = (CellView) event.getSource();
        int row = GridPane.getRowIndex(cellView);
        int col = GridPane.getColumnIndex(cellView);
        Pawn pawn = game.getPawnAt(new Position(row, col));
        if (game.getGameState() == GameState.Move) {
            if (this.game.getToInsert() == null && pawn instanceof Totem) {
                game.setToInsert(pawn.getSymbol());
                System.out.println("Totem choisi : " + game.getToInsert());
            } else if (this.game.getToInsert() != null && pawn == null) {
                Totem chosen = game.findTotem(game.getToInsert().toString());
                if (chosen != null) {
                    game.move(chosen, row, col);
                    System.out.println("Totem : " + chosen + " move en " + row + " et " + col);
                }
            }
        } else if (game.getGameState() == GameState.Insert) {
            if (game.insert(game.getToInsert(), row, col)) {
                this.game.computerTurn();

            }
        }

    }


        /*Pawn pawn = game.getPawnAt(new Position(row, col));
        if (game.getGameState() == GameState.Move) {
            if (this.totemSymbol == null && pawn instanceof Totem) {
                this.totemSymbol = pawn.getSymbol();
                System.out.println("Totem sélectionné : " + totemSymbol);
            } else if (this.totemSymbol != null) {
                Totem chosen = game.findTotem(totemSymbol.toString());
                if (chosen != null) {
                    System.out.println("Totem choisi : " + chosen);
                    if (game.move(chosen, row, col)) { // Si move retourne un booléen pour indiquer le succès
                        //this.totemSymbol = null; // Réinitialise après déplacement
                        System.out.println("Totem déplacé vers (" + row + ", " + col + ")");
                    } else {
                        System.out.println("Déplacement invalide vers (" + row + ", " + col + ")");
                    }
                } else {
                    System.out.println("Aucun totem trouvé pour le symbole : " + cellView.getSymbol());
                }
            }
        } else if (game.getGameState() == GameState.Insert) {
            System.out.println("inserti clic : " + totemSymbol);
            if (game.insert(totemSymbol, row, col)) {
                System.out.println("Insertion réussie en (" + row + ", " + col + ")");
                game.computerTurn();
                this.totemSymbol = null; // Réinitialise après insertion
            } else {
                System.out.println("Insertion échouée en (" + row + ", " + col + ")");
            }
        }*/


    @Override
    public void update(Game game) {
        gameView.update(game);

    }
}