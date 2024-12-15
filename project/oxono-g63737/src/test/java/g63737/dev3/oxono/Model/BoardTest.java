package g63737.dev3.oxono.Model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    private Board board;

    @BeforeEach
    public void setUp() {
        board = new Board();
    }

    @Test
    public void testSetStartTotem() {
        Position oPosition = board.getO();
        Position xPosition = board.getX();

        assertNotNull(board.getPawnAt(oPosition));
        assertNotNull(board.getPawnAt(xPosition));
        assertTrue(board.getPawnAt(oPosition) instanceof Totem);
        assertTrue(board.getPawnAt(xPosition) instanceof Totem);
        assertEquals(Symbol.O, board.getPawnAt(oPosition).getSymbol());
        assertEquals(Symbol.X, board.getPawnAt(xPosition).getSymbol());
    }

    @Test
    public void testGetPawnAt_ValidPosition() {
        Position oPosition = board.getO();
        assertNotNull(board.getPawnAt(oPosition));
    }

    @Test
    public void testGetPawnAt_InvalidPosition() {
        Position invalidPosition = new Position(-1, -1);
        assertThrows(IllegalArgumentException.class, () -> board.getPawnAt(invalidPosition));
    }

    @Test
    public void testIsEmpty_EmptyPosition() {
        Position emptyPosition = new Position(0, 0);
        assertTrue(board.isEmpty(emptyPosition));
    }

    @Test
    public void testIsEmpty_NonEmptyPosition() {
        Position oPosition = board.getO();
        assertFalse(board.isEmpty(oPosition));
    }

    @Test
    public void testMove_ValidMove() {
        Totem totem = new Totem(Symbol.O);
        Position newPosition = new Position(1, 1);
        board.move(totem, newPosition);

        assertEquals(newPosition, board.getO());
        assertTrue(board.getPawnAt(newPosition) instanceof Totem);
        assertNull(board.getPawnAt(new Position(2, 2))); // Old position
    }

    @Test
    public void testIsValidMove_ValidMove() {
        Totem totem = new Totem(Symbol.O);
        Position validMove = new Position(3, 2); // Assume this position is valid
        assertTrue(board.isValidMove(totem, validMove));
    }

    @Test
    public void testIsValidMove_InvalidMove() {
        Totem totem = new Totem(Symbol.O);
        Position invalidMove = new Position(-1, -1);
        assertFalse(board.isValidMove(totem, invalidMove));
    }

    @Test
    public void testGetValidMoves() {
        Totem totem = new Totem(Symbol.O);
        List<Position> validMoves = board.getValidMoves(totem);

        assertNotNull(validMoves);
        assertFalse(validMoves.isEmpty());
        for (Position pos : validMoves) {
            assertTrue(board.isInside(pos));
        }
    }

    @Test
    public void testInsert() {
        Token token = new Token(Symbol.O, Color.PINK);
        Position position = new Position(0, 0);
        board.insert(token, position);

        assertEquals(token, board.getPawnAt(position));
    }

    @Test
    public void testRemove() {
        Position oPosition = board.getO();
        board.remove(oPosition);

        assertTrue(board.isEmpty(oPosition));
    }

    @Test
    public void testIsFull_EmptyBoard() {
        assertFalse(board.isFull());
    }

    @Test
    public void testIsFull_FullBoard() {
        for (int i = 0; i < Board.BOARD_SIZE; i++) {
            for (int j = 0; j < Board.BOARD_SIZE; j++) {
                board.insert(new Token(Symbol.X,Color.PINK), new Position(i, j));
            }
        }
        assertTrue(board.isFull());
    }

    @Test
    public void testFreeCasesLeft() {
        int initialFreeCases = board.freeCasesLeft();
        Position position = new Position(0, 0);
        board.insert(new Token(Symbol.X,Color.BLACK), position);

        assertEquals(initialFreeCases - 1, board.freeCasesLeft());
    }

    @Test
    public void testIsInside_ValidPosition() {
        Position validPosition = new Position(0, 0);
        assertTrue(board.isInside(validPosition));
    }

    @Test
    public void testIsInside_InvalidPosition() {
        Position invalidPosition = new Position(-1, -1);
        assertFalse(board.isInside(invalidPosition));
    }
}
