package Model;

import static Model.Board.BOARD_SIZE;

public class Game {
    private Board board;
    private Player playerBlack;
    private Player playerPink;
    private GameState gameState;

    public Game(Board board, Player playerBlack, Player playerPink, GameState gameState) {
        this.board = board;
        this.playerBlack = playerBlack;
        this.playerPink = playerPink;
        this.gameState = gameState;
    }

    public boolean winColorRow(int row) {
        int count = 1;
        for (int col = 0; col < BOARD_SIZE; col++) {
            Pawn currentPawn = this.board.getPawnAt(new Position(row, col));
            Pawn previousPawn = this.board.getPawnAt(new Position(row, col - 1));
            if (currentPawn instanceof Token && previousPawn instanceof Token) {
                Token currentToken = (Token) currentPawn; //creeer une fonction qui modifie le compteur
                Token previousToken = (Token) previousPawn;
                if (currentToken.getColor() == previousToken.getColor()) {
                    count++;
                    if (count == 4) {
                        return true;
                    }
                } else {
                    count = 1;
                }
            } else {
                count = 1;
            }
        }
        return false;
    }









}
