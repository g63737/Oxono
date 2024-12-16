package g63737.dev3.oxono.Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Board {


    private Pawn[][] board;

    private Position x;

    private Position o;
    public static final int BOARD_SIZE = 6;

    /**
     * Initializes the board with the default size and starting positions for Totems.
     */
    public Board() {
        this.board = new Pawn[BOARD_SIZE][BOARD_SIZE];
        this.setStartTotem();
    }

    public Position getX() {
        return x;
    }

    public void setX(Position x) {
        this.x = x;
    }

    public Position getO() {
        return o;
    }

    public void setO(Position o) {
        this.o = o;
    }

    /**
     * Initializes the starting positions of the Totems on the board.
     */
    public void setStartTotem() {
        this.board[(BOARD_SIZE - 1) / 2][(BOARD_SIZE - 1) / 2] = new Totem(Symbol.O);
        this.board[((BOARD_SIZE - 1) / 2) + 1][((BOARD_SIZE - 1) / 2) + 1] = new Totem(Symbol.X);
        this.setO(new Position((BOARD_SIZE - 1) / 2, (BOARD_SIZE - 1) / 2));
        this.setX(new Position(((BOARD_SIZE - 1) / 2) + 1, ((BOARD_SIZE - 1) / 2) + 1));
    }

    /**
     * Retrieves the pawn at the given position.
     *
     * @param position The position to check.
     * @return The pawn at the specified position, or null if the position is empty.
     * @throws IllegalArgumentException If the position is out of bounds.
     */
    public Pawn getPawnAt(Position position) {
        int row = position.getX();
        int col = position.getY();
        checkRowCol(row, col);
        if (this.board[row][col] != null) {
            return this.board[row][col];
        }
        return null;
    }

    /**
     * Validates whether the given row and column are within the board's bounds.
     *
     * @param row The row index.
     * @param col The column index.
     * @throws IllegalArgumentException If the row or column is out of bounds.
     */

    public void checkRowCol(int row, int col) {
        if (row < 0 || row >= BOARD_SIZE) {
            throw new IllegalArgumentException("Invalid row : " + row);
        }
        if (col < 0 || col >= BOARD_SIZE) {
            throw new IllegalArgumentException("Invalid col : " + col);
        }
    }

    /**
     * Checks if a position on the board is empty.
     *
     * @param p The position to check.
     * @return True if the position is empty, false otherwise.
     */

    public boolean isEmpty(Position p) {
        int posX = p.getX();
        int posY = p.getY();

        return board[posX][posY] == null;

    }

    private Position getTotemPosition(Totem totem) {
        Symbol symbolTotem = totem.getSymbol();
        if (symbolTotem == Symbol.O) {
            return this.o; // Retourne directement la position de O
        } else if (symbolTotem == Symbol.X) {
            return this.x; // Retourne directement la position de X
        }
        throw new IllegalArgumentException("Invalide totem Symbol : " + symbolTotem);
    }

    /**
     * Moves a Totem to a new position.
     *
     * @param totem The Totem to move.
     * @param p The new position.
     */
    public void move(Totem totem, Position p) {
        Symbol totemSymbol = totem.getSymbol();
        if (totemSymbol == Symbol.O) {
            //this.board[p.getX()][p.getY()] = totem;
            this.board[this.o.getX()][this.o.getY()] = null;
            this.o.setX(p.getX());
            this.o.setY(p.getY());
            this.board[this.o.getX()][this.o.getY()] = totem;
        } else if (totemSymbol == Symbol.X) {
            //this.board[p.getX()][p.getY()] = totem;
            this.board[this.x.getX()][this.x.getY()] = null;
            this.x.setX(p.getX());
            this.x.setY(p.getY());
            this.board[this.x.getX()][this.x.getY()] = totem;
        }
    }

    /**
     * Validates if a move is legal for a given Totem.
     *
     * @param totem The Totem to move.
     * @param p The target position.
     * @return True if the move is valid, false otherwise.
     */
    public boolean isValidMove(Totem totem, Position p) {
        Position totemPosition = getTotemPosition(totem);
        int totemRow = totemPosition.getX(),totemCol = totemPosition.getY();
        List<Position> positionsValid = new ArrayList<>();
        directionTotem(totemRow,totemCol,Directions.UP,positionsValid);
        directionTotem(totemRow,totemCol,Directions.DOWN,positionsValid);
        directionTotem(totemRow,totemCol,Directions.LEFT,positionsValid);
        directionTotem(totemRow,totemCol,Directions.RIGHT,positionsValid);
        if(positionsValid.isEmpty()){
            directionTotemEnclaved(totemRow,totemCol,Directions.UP,positionsValid);
            directionTotemEnclaved(totemRow,totemCol,Directions.DOWN,positionsValid);
            directionTotemEnclaved(totemRow,totemCol,Directions.LEFT,positionsValid);
            directionTotemEnclaved(totemRow,totemCol,Directions.RIGHT,positionsValid);
        }if (positionsValid.isEmpty()) {
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board.length; j++) {
                    if (isEmpty(new Position(i, j))) {
                        positionsValid.add(new Position(i, j));
                    }
                }
            }
        }
        return positionsValid.contains(p);
    }

    /**
     * Retrieves all valid moves for a given Totem.
     *
     * @param totem The Totem for which to retrieve valid moves.
     * @return An unmodifiable list of valid positions.
     */

    public List<Position> getValidMoves(Totem totem) {
        Position totemPosition = getTotemPosition(totem);
        int totemRow = totemPosition.getX(),totemCol = totemPosition.getY();
        List<Position> positionsValid = new ArrayList<>();
        directionTotem(totemRow,totemCol,Directions.UP,positionsValid);
        directionTotem(totemRow,totemCol,Directions.DOWN,positionsValid);
        directionTotem(totemRow,totemCol,Directions.LEFT,positionsValid);
        directionTotem(totemRow,totemCol,Directions.RIGHT,positionsValid);
        if(positionsValid.isEmpty()){
            directionTotemEnclaved(totemRow,totemCol,Directions.UP,positionsValid);
            directionTotemEnclaved(totemRow,totemCol,Directions.DOWN,positionsValid);
            directionTotemEnclaved(totemRow,totemCol,Directions.LEFT,positionsValid);
            directionTotemEnclaved(totemRow,totemCol,Directions.RIGHT,positionsValid);
        }if (positionsValid.isEmpty()) {
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board.length; j++) {
                    if (isEmpty(new Position(i, j))) {
                        positionsValid.add(new Position(i, j));
                    }
                }
            }
        }
        return Collections.unmodifiableList(positionsValid);
    }

    /**
     * Searches for and returns a totem that matches the specified symbol.
     *
     * This method scans the game board for a totem that matches the symbol passed as the input parameter.
     * The symbol is determined based on the input string: "o" corresponds to {@link Symbol#O},
     * and any other value corresponds to {@link Symbol#X}.
     * If a matching totem is found, it is returned. If no totem is found, an {@link IllegalArgumentException}
     * is thrown indicating no totem exists for the given symbol.
     *
     * @param str The string representing the symbol of the totem to search for ("o" for {@link Symbol#O},
     *            any other value for {@link Symbol#X}).
     * @return The totem that matches the specified symbol.
     * @throws IllegalArgumentException If no totem with the specified symbol is found on the board.
     */
    public Totem findTotem(String str) {
        Symbol symbol = (str.equalsIgnoreCase("o")) ? Symbol.O : Symbol.X;
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                Pawn pawn = this.getPawnAt(new Position(i, j));
                if (pawn instanceof Totem && symbol == pawn.getSymbol()) {
                    return (Totem) pawn;
                }
            }
        }
        throw new IllegalArgumentException("there is no Totem");
    }

    private void directionTotem(int totemRow, int totemCol, Directions d, List<Position> positions){
        Position position = new Position(totemRow,totemCol);
        if(isInside(position)){
            while(isInside(position.move(d)) && isEmpty(position.move(d)) ){
                position = position.move(d);
                positions.add(position);
            }
        }
    }

    private void directionTotemEnclaved(int totemRow, int totemCol, Directions d, List<Position> positions){
        Position position = new Position(totemRow,totemCol);
        if(isInside(position)){
            while(isInside(position.move(d)) && !isEmpty(position.move(d))){
                position = position.move(d);
                System.out.println("boucle :" + position);
            }
            if(isInside(position.move(d)) && isEmpty(position.move(d))) {
                System.out.println("position ajoutée: " + position);
                positions.add(position.move(d)); //j'ajoute la position vide mis à jours
            }
        }
    }

    /**
     * Inserts a token at the specified position on the board.
     *
     * @param token The token to be inserted.
     * @param p The position where the token will be inserted.
     * @throws ArrayIndexOutOfBoundsException if the position is outside the board's boundaries.
     */
    public void insert(Token token, Position p) {
        this.board[p.getX()][p.getY()] = token;
    }

    /**
     * Removes the token at the specified position on the board.
     * @param p The position from which the token will be removed.
     * @throws ArrayIndexOutOfBoundsException if the position is outside the board's boundaries.
     */
    public void remove(Position p){
        board[p.getX()][p.getY()] = null;
    }

    /**
     * Checks whether inserting a token at the specified position is valid.
     *
     * A valid insertion is determined based on the game rules, particularly regarding
     * adjacent cells to the totem associated with the token. If no adjacent cells are valid,
     * any empty cell on the board becomes valid for insertion.
     *
     * @param token The token to be inserted.
     * @param p The position to check for valid insertion.
     * @return {@code true} if the insertion is valid; {@code false} otherwise.
     */
    public boolean isValidInsert(Token token, Position p){
        int totemRow = (token.getSymbol() == Symbol.O) ? this.o.getX() : this.x.getX();
        int totemCol = (token.getSymbol() == Symbol.O) ? this.o.getY() : this.x.getY();
        Position positionTotem = new Position(totemRow,totemCol);
        List<Position> positionsValid = new ArrayList<>();
        if(isInside(positionTotem.move(Directions.UP)) && isEmpty(positionTotem.move(Directions.UP))){
            positionsValid.add(positionTotem.move(Directions.UP));
        }
        if(isInside(positionTotem.move(Directions.DOWN))&& isEmpty(positionTotem.move(Directions.DOWN))){
            positionsValid.add(positionTotem.move(Directions.DOWN));
        }
        if(isInside(positionTotem.move(Directions.LEFT))&& isEmpty(positionTotem.move(Directions.LEFT))){
            positionsValid.add(positionTotem.move(Directions.LEFT));
        }
        if(isInside(positionTotem.move(Directions.RIGHT)) && isEmpty(positionTotem.move(Directions.RIGHT))){
            positionsValid.add(positionTotem.move(Directions.RIGHT));
        }
        if(positionsValid.isEmpty()){
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board.length; j++) {
                    if (isEmpty(new Position(i, j))) {
                        positionsValid.add(new Position(i, j));
                    }
                }
            }
        }
        return positionsValid.contains(p);
    }

    /**
     * Returns a list of valid positions for inserting a token based on the given symbol.
     *
     * Valid positions are calculated based on the cells adjacent to the totem
     * corresponding to the symbol. If no adjacent positions are valid, all empty cells
     * on the board are included in the list.
     *
     * @param symbol The symbol of the token to be inserted.
     * @return An unmodifiable list of valid positions for insertion.
     */
    public List<Position> getValidInserts(Symbol symbol){
        int totemRow = (symbol == Symbol.O) ? this.o.getX() : this.x.getX();
        int totemCol = (symbol == Symbol.O) ? this.o.getY() : this.x.getY();
        Position positionTotem = new Position(totemRow,totemCol);
        List<Position> positionsValid = new ArrayList<>();
        if(isInside(positionTotem.move(Directions.UP)) && isEmpty(positionTotem.move(Directions.UP))){
            positionsValid.add(positionTotem.move(Directions.UP));
        }
        if(isInside(positionTotem.move(Directions.DOWN))&& isEmpty(positionTotem.move(Directions.DOWN))){
            positionsValid.add(positionTotem.move(Directions.DOWN));
        }
        if(isInside(positionTotem.move(Directions.LEFT))&& isEmpty(positionTotem.move(Directions.LEFT))){
            positionsValid.add(positionTotem.move(Directions.LEFT));
        }
        if(isInside(positionTotem.move(Directions.RIGHT)) && isEmpty(positionTotem.move(Directions.RIGHT))){
            positionsValid.add(positionTotem.move(Directions.RIGHT));
        }
        if(positionsValid.isEmpty()){
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board.length; j++) {
                    if (isEmpty(new Position(i, j))) {
                        positionsValid.add(new Position(i, j));
                    }
                }
            }
        }
        return Collections.unmodifiableList(positionsValid);
    }
    /**
     * Checks if the board is completely full, meaning no cells are empty.
     *
     * @return {@code true} if the board is full; {@code false} otherwise.
     */

    public boolean isFull() {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (this.isEmpty(new Position(row, col))) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Returns the number of remaining empty cells on the board.
     *
     * @return The number of empty cells.
     */
    public int freeCasesLeft() {
        int cpt = 0;
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (this.isEmpty(new Position(row, col))) {
                    cpt++;
                }
            }
        }
        return cpt;
    }
    /**
     * Checks whether a given position is within the boundaries of the board.
     *
     * @param p The position to be checked.
     * @return {@code true} if the position is within the board's boundaries; {@code false} otherwise.
     */
    public boolean isInside(Position p){
        int x = p.getX();
        int y = p.getY();
        return x < BOARD_SIZE && x >= 0 && y < BOARD_SIZE && y >= 0;

    }
}