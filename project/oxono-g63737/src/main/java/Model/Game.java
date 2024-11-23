package Model;

import static Model.Board.BOARD_SIZE;

public class Game {
    private Board board;
    private Player playerBlack;
    private Player playerPink;
    private Player player;
    private GameState gameState;

    public Game() {
        this.board = new Board();
        this.playerBlack = new Player(8,8,Color.BLACK);
        this.playerPink = new Player(8,8,Color.PINK);
        this.player = playerPink;
        //this.gameState = gameState;
    }

    private final String RESET = "\u001B[0m";
    private final String PINK = "\u001B[35m";
    private final String BLACK = "\u001B[30m";
    private final String BLUE = "\u001B[34m";

    public void display() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                Pawn pawn = this.board.getPawnAt(new Position(i, j));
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
                switchPlayer();
                return true;
            }
        }return false;
    }
    public void switchPlayer(){
        if(this.player == this.playerBlack){
            this.player =  playerPink;
        }
        else{
            this.player = playerBlack;
        }
    }

    public Totem findTotem(String str){
        if(str.equalsIgnoreCase("o")){


        }
    }
}















