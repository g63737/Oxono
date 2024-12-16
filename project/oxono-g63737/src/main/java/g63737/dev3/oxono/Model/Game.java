package g63737.dev3.oxono.Model;

import g63737.dev3.oxono.Util.Observable;
import g63737.dev3.oxono.Util.Observer;

import java.util.ArrayList;
import java.util.List;

import static g63737.dev3.oxono.Model.Board.BOARD_SIZE;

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


    public Game() {
        this.board = new Board();
        this.playerPink = new Player(8, 8, Color.PINK);
        this.playerBlack = new ComputerPlayer(8, 8, Color.BLACK, new RandomStrategy());
        this.currentPlayer = playerPink;
        this.commandManager = new CommandManager();
        this.observerList = new ArrayList<>();
        this.gameState = GameState.Move;
    }

    public GameState getGameState() {
        return gameState;
    }


    public int getSize() {
        return BOARD_SIZE;
    }

    public Pawn getPawnAt(Position position) {
        return this.board.getPawnAt(position);
    }

    public Symbol getToInsert(){
        return toInsert;
    }

    public void setToInsert(Symbol toInsert){
        this.toInsert = toInsert;
    }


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

    public boolean move(Totem totem, int row, int col) {
        if(gameState == GameState.Move){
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
    private void switchPlayer() {
        if (this.currentPlayer == playerBlack) {
            this.currentPlayer = playerPink;
        } else {
            this.currentPlayer = playerBlack;
        }
    }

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

    public Player getPlayer() {
        return this.currentPlayer;

    }

    /*public void computerPlayer(){
        Totem totem = currentPlayer.randomTotem(board);
        Position movePos = currentPlayer.moveTotem(board,totem);
        this.move(totem, movePos.getX(), movePos.getY());
        Position insertPos = currentPlayer.insertToken(board, totem.getSymbol());
        this.insert(totem.getSymbol(),insertPos.getX(),insertPos.getY());
    }*/


    /*public void decreaseToken(Symbol symbol) {
        if (symbol == Symbol.X) {
            currentPlayer.decreaseX(); // Appelle la méthode dans Player
        } else if (symbol == Symbol.O) {
            currentPlayer.decreaseO(); // Appelle la méthode dans Player
        } else {
            throw new IllegalArgumentException("Invalid symbol: " + symbol);
        }
    }*/

    public Totem findTotem(String str) {
        return this.board.findTotem(str);
    }

    public boolean isValidMoveTotem(Totem totem, Position position){
        return board.isValidMove(totem,position);
    }

    public boolean isValidInsertToken(Token token, Position position){
        return board.isValidInsert(token,position);
    }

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

    public boolean undoInsertToken(){
        if(commandManager.canUndo()){
            commandManager.undo();
            this.gameState = GameState.Move;
            notifyObservers();
            return true;
        }
        return false;
    }

    public boolean redoMoveTotem(){
        if(commandManager.canRedo()){
            commandManager.redo();
            this.gameState = GameState.Insert;
            notifyObservers();
            return true;
        }
        return false;
    }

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

















