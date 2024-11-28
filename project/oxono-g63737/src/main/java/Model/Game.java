package Model;

import static Model.Board.BOARD_SIZE;

public class Game {
    private Board board;
    private Player playerBlack;
    private Player playerPink;
    private Player currentPlayer;
    private GameState gameState;

    public Game() {
        this.board = new Board();
        this.playerBlack = new Player(8, 8, Color.BLACK);
        this.playerPink = new Player(8, 8, Color.PINK);
        this.currentPlayer = playerPink;
        //this.board.insert(new Token(Symbol.O, Color.BLACK), new Position(1, 0));
        //this.board.insert(new Token(Symbol.O, Color.BLACK), new Position(3, 0));
        //this.board.insert(new Token(Symbol.O, Color.BLACK), new Position(2, 1));
        //this.board.insert(new Token(Symbol.O, Color.BLACK), new Position(2, 5));
        //this.board.insert(new Token(Symbol.O, Color.BLACK), new Position(2, 3));
        //this.board.insert(new Token(Symbol.O, Color.BLACK), new Position(2, 4));
        //this.board.insert(new Token(Symbol.O, Color.BLACK), new Position(0, 2));
        //this.board.insert(new Token(Symbol.O, Color.BLACK), new Position(1, 2));
        //this.board.insert(new Token(Symbol.O, Color.BLACK), new Position(3, 2));
        //this.board.insert(new Token(Symbol.O, Color.BLACK), new Position(4, 2));
        //this.board.insert(new Token(Symbol.O, Color.BLACK), new Position(5, 2));

        //this.gameState = gameState;
    }

    public int getSize() {
        return BOARD_SIZE;
    }

    public Pawn getPawnAt(Position position) {
        return this.board.getPawnAt(position);
    }

    /*public void display() {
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

    }*/

    public boolean winRow(int row) {
        int count = 1; // initialiser le compteur
        for (int col = 1; col < BOARD_SIZE; col++) { // commence à 1 pour éviter col - 1 hors limite
            Pawn currentPawn = this.board.getPawnAt(new Position(row, col));
            Pawn previousPawn = this.board.getPawnAt(new Position(row, col - 1));

            count = updateCounter(count, currentPawn, previousPawn); // appelle la fonction utilitaire

            if (count == 4) { // condition de victoire
                switchPlayer(); //afin d'éviter que le perdant gagne a la place du gagnat dans le insert, car après un insert, on switch de player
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
                switchPlayer();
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

    /*public boolean surrender(char quit) {
        return quit == 'q';
    }*/

    public boolean move(Totem totem, int row, int col) {
        Position position = new Position(row, col);
        if (board.isValidMove(totem, position)) {
            board.move(totem, position);
            return true;
        }
        return false;
    }


    public boolean insert(Symbol symbol, int row, int col) {
        Position position = new Position(row, col);
        //Pawn pawn = board.getPawnAt(position);
        //if (pawn instanceof Token) {
        //    Token token = (Token) pawn;
        Token token = new Token(symbol, this.currentPlayer.getColor());
        if (board.isValidInsert(token, position)) {
            board.insert(token, position);
            this.decreaseToken(symbol);
            switchPlayer();
            return true;
        }
        //}
        return false;
    }

    public void switchPlayer() {
        if (this.currentPlayer == this.playerBlack) {
            this.currentPlayer = playerPink;
        } else {
            this.currentPlayer = playerBlack;
        }
    }

    public Player getPlayer() {
        return this.currentPlayer;

    }


    public void decreaseToken(Symbol symbol) {
        if (symbol == Symbol.X) {
            currentPlayer.decreaseX(); // Appelle la méthode dans Player
        } else if (symbol == Symbol.O) {
            currentPlayer.decreaseO(); // Appelle la méthode dans Player
        } else {
            throw new IllegalArgumentException("Invalid symbol: " + symbol);
        }
    }

    public Totem findTotem(String str) {
        Symbol symbol = (str.equalsIgnoreCase("o")) ? Symbol.O : Symbol.X;
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                Pawn pawn = board.getPawnAt(new Position(i, j));
                if (pawn instanceof Totem && symbol == pawn.getSymbol()) {
                    return (Totem) pawn;
                }
            }
        }
        throw new IllegalArgumentException("there is no Totem");
    }
}

















