package g63737.dev3.oxono.Model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import g63737.dev3.oxono.Model.*;

public class GameTest {

    private Game game;

    @BeforeEach
    public void setUp() {
        game = new Game();
    }

    @Test
    public void testMoveValid() {
        Totem totem = game.findTotem("O");
        assertTrue(game.move(totem, 2, 3), "Move should be valid");
    }

    @Test
    public void testMoveInvalid() {
        Totem totem = new Totem(Symbol.O);
        int row = -1; // Position invalide
        int col = 0;

        assertFalse(game.move(totem, row, col), "Move should be invalid");
    }

    @Test
    public void testInsertValid() {
        game.move(game.findTotem("O"), 2, 3); // Un mouvement valide d'abord
        assertTrue(game.insert(Symbol.O, 2, 4), "Insert should be valid");
    }

    @Test
    public void testInsertInvalid() {
        assertFalse(game.insert(Symbol.O, 0, 0), "Insert should be invalid in the same position");
    }

    @Test
    public void testWinRow() {
        // On simule une victoire par ligne
        game.move(game.findTotem("O"), 2, 3);
        game.insert(Symbol.O, 1, 3);
        game.move(game.findTotem("O"), 2, 4);
        game.insert(Symbol.O, 1, 4);
        game.move(game.findTotem("O"), 2, 5);
        game.insert(Symbol.O, 1, 5);
        game.move(game.findTotem("O"), 2, 2);
        game.insert(Symbol.O, 1, 2);

        assertTrue(game.winRow(1), "Player should win in the row");
    }

    @Test
    public void testWinCol() {
        // On simule une victoire par colonne
        game.move(game.findTotem("O"), 3, 2);
        game.insert(Symbol.O, 3, 1);
        game.move(game.findTotem("O"), 4, 2);
        game.insert(Symbol.O, 4, 1);
        game.move(game.findTotem("O"), 5, 2);
        game.insert(Symbol.O, 5, 1);
        game.move(game.findTotem("O"), 2, 2);
        game.insert(Symbol.O, 2, 1);

        assertTrue(game.winCol(1), "Player should win in the column");
    }


    @Test
    public void testUndoMove() {
        Totem totem = game.findTotem("O");
        game.move(totem, 2, 3);
        assertNull(game.getPawnAt(new Position(2,2))); //je mets la case en null
        assertNotNull(game.getPawnAt(new Position(2,3))); //la case est rempli
        game.undoInsertToken();

        assertNull(game.getPawnAt(new Position(2,3)));
        assertNotNull(game.getPawnAt(new Position(2,2)));
    }

    @Test
    public void testRedoMove() {
        Totem totem = game.findTotem("O");
        game.move(totem, 2, 3);
        assertNull(game.getPawnAt(new Position(2,2))); //je mets la case en null
        assertNotNull(game.getPawnAt(new Position(2,3))); //la case est rempli
        game.undoInsertToken();

        assertNull(game.getPawnAt(new Position(2,3)));
        assertNotNull(game.getPawnAt(new Position(2,2)));
        game.redoMoveTotem();
        assertNull(game.getPawnAt(new Position(2,2)));
        assertNotNull(game.getPawnAt(new Position(2,3)));

    }

}
