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

    public boolean winRow(int row) {
        int count = 1; // initialiser le compteur
        for (int col = 1; col < BOARD_SIZE; col++) { // commence à 1 pour éviter col - 1 hors limite
            Pawn currentPawn = this.board.getPawnAt(new Position(row, col));
            Pawn previousPawn = this.board.getPawnAt(new Position(row, col - 1));

            count = updateCounter(count, currentPawn, previousPawn); // appelle la fonction utilitaire

            if (count == 4) { // condition de victoire
                return true;
            }
        }
        return false; // pas de victoire trouvée
    }

    public boolean winCol(int col) {
        int count = 1; //initialiser le compteur
        for (int row = 1; row < BOARD_SIZE; row++) {
            Pawn currentPawn = this.board.getPawnAt(new Position(row, col));
            Pawn previousPawn = this.board.getPawnAt(new Position(row - 1, col));

            count = updateCounter(count, currentPawn, previousPawn);
            if (count == 4) {
                return true;
            }
        }
        return false;
    }

    private int updateCounter(int count, Pawn currentPawn, Pawn previousPawn) {
        if (currentPawn instanceof Token && previousPawn instanceof Token) {
            Token currentToken = (Token) currentPawn;
            Token previousToken = (Token) previousPawn;

            if (currentToken.getColor() == previousToken.getColor()
                    || currentToken.getSymbol() == previousToken.getSymbol()) {
                return count + 1; // Incrémenter si les couleurs correspondent
            }
        }
        return 1; // Réinitialiser le compteur si les couleurs ou symboles diffèrent ou si un des pions n'est pas un jeton
    }

    public boolean draw() {
        if (board.isFull()) {
            System.out.println("End of the game, no one won !");
            return true;
        } else {
            return false;
        }
    }

    public boolean surrender(char quit) {
     return quit == 'q';
    }

    public boolean move(int row, int col) {
        Position position = new Position(row, col);
        Pawn pawn = board.getPawnAt(position);
        if (pawn instanceof Totem) {
            Totem totem = (Totem) pawn;
            if (board.isValidMove(totem, position)) {
                board.move(totem, position);
                return true;
            }
        }
        return false;
    }


    public boolean insert(int row, int col){
        Position position = new Position(row,col);
        Pawn pawn = board.getPawnAt(position);
        if(pawn instanceof Token){
            Token token = (Token) pawn;
            if(board.isValidInsert(token,position)){
                board.insert(token,position);
                return true;
            }
        }return false;
    }
    public Player switchPlayer(Player player){
        if(player.getColor() == Color.BLACK){
            return playerPink;
        }
        else{
            return playerBlack;
        }
    }
}















