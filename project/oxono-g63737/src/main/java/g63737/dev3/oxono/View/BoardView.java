package g63737.dev3.oxono.View;

import g63737.dev3.oxono.Model.Pawn;
import g63737.dev3.oxono.Model.Position;
import g63737.dev3.oxono.Model.Totem;
import javafx.scene.layout.GridPane;
import g63737.dev3.oxono.Model.Game;

public class BoardView extends GridPane {
    private Game game;
    private CellView[][] cells;

    public BoardView(Game game) {
        this.game = game;
        this.cells = new CellView[game.getSize()][game.getSize()];
        initializeBoard();
    }

    private void initializeBoard() {
        for (int row = 0; row < game.getSize(); row++) {
            for (int col = 0; col < game.getSize(); col++) {
                CellView cell = new CellView(row, col);
                cells[row][col] = cell;
                this.add(cell, col, row);
            }
        }
    }

    // Initialise les totems
   /* private void initializeTotems() {
        Totem totemO = game.findTotem("O");
        Totem totemX = game.findTotem("X");

        // Mettre à jour les cellules avec les totems existants
        updateCellView(totemO, findTotemPosition(totemO));
        updateCellView(totemX, findTotemPosition(totemX));
    }*/
    // Trouve la position d'un totem sur le plateau
    private Position findTotemPosition(Totem totem) {
        for (int row = 0; row < game.getSize(); row++) {
            for (int col = 0; col < game.getSize(); col++) {
                if (game.getPawnAt(new Position(row, col)) == totem) {
                    return new Position(row, col);
                }
            }
        }
        return null; // Si non trouvé
    }
    // Met à jour la vue de la cellule en fonction de l'objet (Totem ou Token)
    private void updateCellView(Pawn pawn, Position position) {
        if (position != null && pawn != null) {
            CellView cell = cells[position.getX()][position.getY()];
            cell.update(pawn);
        }
    }

    public void updateView() {
    }
}