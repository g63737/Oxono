package g63737.dev3.oxono.View;

import g63737.dev3.oxono.Model.*;

import static g63737.dev3.oxono.Model.Board.BOARD_SIZE;

public class OxonoConsoleView {

    private Game game;

    private final String RESET = "\u001B[0m";
    private final String PINK = "\u001B[35m";
    private final String BLACK = "\u001B[30m";
    private final String BLUE = "\u001B[34m";

    public OxonoConsoleView(Game game) {
        this.game = game;
    }
    public void display() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                Pawn pawn = this.game.getPawnAt(new Position(i, j));
                if (pawn == null) {
                    System.out.print(". ");
                } else if (pawn instanceof Token) {
                    Color color = ((Token) pawn).getColor();
                    if (color == Color.PINK) {
                        System.out.print(PINK + pawn.getSymbol() + RESET + " ");
                    }
                    if (color == Color.BLACK) {
                        System.out.print(BLACK + pawn.getSymbol() + RESET + " ");
                    }

                } else {
                    System.out.print(BLUE + pawn.getSymbol() + RESET + " ");
                }
            }
            System.out.println();
        }

    }


}
