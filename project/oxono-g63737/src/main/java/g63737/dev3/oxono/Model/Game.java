package g63737.dev3.oxono.Model;

import g63737.dev3.oxono.Util.Observable;
import g63737.dev3.oxono.Util.Observer;

import java.util.ArrayList;
import java.util.List;

import static g63737.dev3.oxono.Model.Board.BOARD_SIZE;

/**
 * Represents a game of Oxono.
 *
 * The {@link Game} class manages the core logic of the game, including player actions,
 * game state transitions, and interactions with the game board. It also implements the
 * {@link Observable} interface to notify observers about changes in the game state.
 */
public class Game implements Observable {
    private Board board;
    private ComputerPlayer playerBlack;
    private Player playerPink;
    private Player currentPlayer;
    private GameState gameState;
    private Symbol toInsert;
    private boolean gameOver;

    private List<Observer> observerList;
    private CommandManager commandManager;


    /**
     * Initializes a new game with an empty board, players, and a command manager
     * to handle player actions.
     */
    public Game() {
        this.board = new Board();
        this.playerPink = new Player(8, 8, Color.PINK);
        this.playerBlack = new ComputerPlayer(8, 8, Color.BLACK, new RandomStrategy());
        this.currentPlayer = playerPink;
        this.commandManager = new CommandManager();
        this.observerList = new ArrayList<>();
        this.gameState = GameState.Move;
    }
    /**
     * Returns the current state of the game.
     *
     * @return The {@link GameState} representing the current phase of the game.
     */

    public GameState getGameState() {
        return gameState;
    }

    /**
     * Returns the size of the game board.
     *
     * @return The size of the board.
     */
    public int getSize() {
        return BOARD_SIZE;
    }

    /**
     * Retrieves the pawn located at the specified position on the board.
     *
     * @param position The {@link Position} to inspect.
     * @return The {@link Pawn} at the given position, or null if the position is empty.
     */
    public Pawn getPawnAt(Position position) {
        return this.board.getPawnAt(position);
    }

    /**
     * Gets the symbol to be inserted next.
     *
     * @return The {@link Symbol} to be inserted.
     */
    public Symbol getToInsert(){
        return toInsert;
    }


    /**
     * Sets the symbol to be inserted.
     *
     * @param toInsert The {@link Symbol} to be set for insertion.
     */
    public void setToInsert(Symbol toInsert){
        this.toInsert = toInsert;
    }

    /**
     * Checks for a win condition in the specified row.
     *
     * @param row The row to check.
     * @return true if a player has won in this row; false otherwise.
     */

    public boolean winRow(int row) {
        int count = 1; // initialiser le compteur
        for (int col = 1; col < BOARD_SIZE; col++) { // commence à 1 pour éviter col - 1 hors limite
            Pawn currentPawn = this.board.getPawnAt(new Position(row, col));
            Pawn previousPawn = this.board.getPawnAt(new Position(row, col - 1));

            count = updateCounter(count, currentPawn, previousPawn); // appelle la fonction utilitaire

            if (count == 4) {// condition de victoire
                gameState = GameState.Win;
                switchPlayer(); //afin d'éviter que le perdant gagne a la place du gagnant dans le insert, car après un insert, on switch de player
                notifyObservers();
                return true;
            }
        }
        return false; // pas de victoire trouvée
    }
    /**
     * Checks for a win condition in the specified column.
     *
     * @param col The column to check.
     * @return true if a player has won in this column; false otherwise.
     */

    public boolean winCol(int col) {
        int count = 1; //initialiser le compteur
        for (int row = 1; row < BOARD_SIZE; row++) {
            Pawn currentPawn = this.board.getPawnAt(new Position(row, col));
            Pawn previousPawn = this.board.getPawnAt(new Position(row - 1, col));

            count = updateCounter(count, currentPawn, previousPawn);
            if (count == 4) {
                gameState = GameState.Win;
                switchPlayer();
                notifyObservers();
                return true;
            }
        }
        return false;
    }

    /**
     * Updates the counter for consecutive matching pawns.
     *
     * @param count The current count of consecutive matches.
     * @param currentPawn The current {@link Pawn} being checked.
     * @param previousPawn The previous {@link Pawn} in the sequence.
     * @return The updated count of matches.
     */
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

    /**
     * Checks if the game is a draw.
     *
     * @return true if the board is full and no player has won; false otherwise.
     */
    public boolean draw() {
        if (board.isFull()) {
            System.out.println("End of the game, no one won !");
            return true;
        } else {
            return false;
        }
    }

    /**
     * Handles a player surrendering, ending the game and declaring the other player as the winner.
     */
    public void surrender() {
        if (gameOver) {
            System.out.println("La partie est déjà terminée.");
            return;
        }
        Player loser = currentPlayer;
        Player winner = (loser == playerPink) ? playerBlack : playerPink;
        gameOver = true;
        System.out.println("Le joueur " + loser + " s'est rendu.");
        System.out.println("Le joueur " + winner + " est déclaré vainqueur !");
        notifyObservers();
    }

    /**
     * Executes a move with the specified totem to a given position.
     *
     * @param totem The {@link Totem} to move.
     * @param row The target row.
     * @param col The target column.
     * @return true if the move is valid and executed; false otherwise.
     */

    public boolean move(Totem totem, int row, int col) {
        if(gameState == GameState.Move){
            if (totem.getSymbol() == Symbol.O && !currentPlayer.hasTokenO()) {
                return false;
            } else if (totem.getSymbol() == Symbol.X && !currentPlayer.hasTokenX()) {
                return false;
            }
            Position position = new Position(row, col);
            if (board.isValidMove(totem, position)) {
                this.toInsert = totem.getSymbol();
                if(totem.getSymbol() == Symbol.O) {
                    MoveCommand command = new MoveCommand(board, position, totem, board.getO().getX(),board.getO().getY());
                    commandManager.doIt(command);
                    board.move(totem,position);
                    this.gameState = GameState.Insert;
                    notifyObservers();
                    return true;
                }if(totem.getSymbol() == Symbol.X){
                    MoveCommand command = new MoveCommand(board,position,totem,board.getX().getX(),board.getX().getY());
                    commandManager.doIt(command);
                    board.move(totem,position);
                    this.gameState = GameState.Insert;
                    notifyObservers();
                    return true;
                }
            }
        }
        this.toInsert = null;
        return false;
    }

    /**
     * Attempts to insert a token with the given symbol at the specified position on the board.
     *
     * @param symbol The {@link Symbol} of the token to be inserted.
     * @param row The row index where the token should be inserted.
     * @param col The column index where the token should be inserted.
     * @return true if the insertion is valid and successfully performed; false otherwise.
     */
    public boolean insert(Symbol symbol, int row, int col) {
        if(gameState == GameState.Insert){
            Position position = new Position(row, col);
            Token token = new Token(symbol, this.currentPlayer.getColor());
            if (board.isValidInsert(token, position)) {
                InsertCommand command = new InsertCommand(board, token, symbol, position, this.currentPlayer);
                commandManager.doIt(command);
                board.insert(token, position);
                switchPlayer();
                this.gameState = GameState.Move;
                this.toInsert = null;
                notifyObservers();
                return true;
            }
        }
        return false;
    }

    /**
     * Switches the current player to the other player.
     */
    private void switchPlayer() {
        if (this.currentPlayer == playerBlack) {
            this.currentPlayer = playerPink;
        } else {
            this.currentPlayer = playerBlack;
        }
    }

    /**
     * Executes the computer player's turn. The computer moves a random totem to a valid position
     * and inserts a token based on its strategy.
     *
     * @return true if the computer successfully completes its turn; false otherwise.
     */

   public boolean computerTurn(){
        if(this.currentPlayer == playerBlack){
            Totem totem = this.playerBlack.randomTotem(this.board);
            Position posTotem = playerBlack.posTotem(this.board,totem);
            this.move(totem, posTotem.getX(), posTotem.getY());
            Position posToken = playerBlack.posToken(board, totem.getSymbol());
            this.insert(totem.getSymbol(), posToken.getX(), posToken.getY());
            //notifyObservers();
            return true;
        }
        return false;
   }

    /**
     * Retrieves the current player.
     *
     * @return The {@link Player} object representing the current player.
     */
    public Player getPlayer() {
        return this.currentPlayer;

    }

    /**
     * Finds a {@link Totem} on the board based on its string representation.
     *
     * @param str The string representation of the totem.
     * @return The {@link Totem} object if found; null otherwise.
     */

    public Totem findTotem(String str) {
        return this.board.findTotem(str);
    }

    /**
     * Checks if a move for the specified totem to the given position is valid.
     *
     * @param totem The {@link Totem} to move.
     * @param position The {@link Position} to validate.
     * @return true if the move is valid; false otherwise.
     */
    public boolean isValidMoveTotem(Totem totem, Position position){
        return board.isValidMove(totem,position);
    }

    /*public boolean isValidInsertToken(Token token, Position position){
        return board.isValidInsert(token,position);
    }*/

    /**
     * Undoes the last totem move.
     *
     * @return true if the undo was successful; false otherwise.
     */

    public boolean undoMoveTotem(){
        if(commandManager.canUndo()){
            commandManager.undo();
            commandManager.undo();
            commandManager.undo();
            commandManager.undo();
            this.gameState = GameState.Move;
            notifyObservers();
            return true;
        }
        return false;
    }



    /**
     * Undoes the last token insertion.
     *
     * @return true if the undo was successful; false otherwise.
     */
    public boolean undoInsertToken(){
        if(commandManager.canUndo()){
            commandManager.undo();
            this.gameState = GameState.Move;
            notifyObservers();
            return true;
        }
        return false;
    }

    /**
     * Redoes the last undone totem move.
     *
     * @return true if the redo was successful; false otherwise.
     */

    public boolean redoMoveTotem(){
        if(commandManager.canRedo()){
            commandManager.redo();
            this.gameState = GameState.Insert;
            notifyObservers();
            return true;
        }
        return false;
    }
    /**
     * Redoes the last undone token insertion.
     *
     * @return true if the redo was successful; false otherwise.
     */

    public boolean redoInsertToken() {
        if (commandManager.canRedo()) {
            commandManager.redo();
            commandManager.redo();
            commandManager.redo();
            this.gameState = GameState.Move;
            notifyObservers();
            return true;
        }
        return false;
    }


    public int[] getTokensOf(Color color) {
        if (color == Color.PINK) {
            return new int[]{playerPink.getToken_O(), playerPink.getToken_X()};
        }
        else {
            return new int[]{playerBlack.getToken_O(), playerBlack.getToken_X()};
        }
    }

    

    public int freeCasesLeft() {
        return board.freeCasesLeft();
    }
    public void notifyObservers() {
        for(Observer o : this.observerList){
            o.update(this);
        }
    }
    @Override
    public void registered(Observer o) {
        if(!observerList.contains(o)){
            observerList.add(o);
        }
    }

    @Override
    public void unregistered(Observer o) {
        if(observerList.contains(o)){
            observerList.remove(o);
        }
    }
}

















