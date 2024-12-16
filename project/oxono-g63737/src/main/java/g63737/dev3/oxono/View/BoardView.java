package g63737.dev3.oxono.View;

import g63737.dev3.oxono.Model.Pawn;
import g63737.dev3.oxono.Model.Position;
import g63737.dev3.oxono.Model.Totem;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import g63737.dev3.oxono.Model.Game;

public class BoardView extends GridPane {
    private CellView[][] cells;
    private int size;

    public BoardView(int size) {
        this.size = size;
        this.cells = new CellView[size][size];
        initializeBoard();

        this.setAlignment(Pos.CENTER); // Centre le plateau dans son conteneur parent
        this.setHgap(5); // Optionnel : espace horizontal entre les cellules
        this.setVgap(5); // Optionnel : espace vertical entre les cellules
    }

    private void initializeBoard() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                CellView cell = new CellView(row, col);
                cells[row][col] = cell;
                this.add(cell, col, row);
            }
        }
    }


    public void updateView(Game game) {
        for (int i = 0; i < game.getSize(); i++) {
            for (int j = 0; j < game.getSize(); j++) {
                this.cells[i][j].update(game.getPawnAt(new Position(i, j)));
            }
        }
    }

    int getSize() {
        return size;
    }

    CellView getCellAt(int row, int col) {
        return this.cells[row][col];
    }
}