package g63737.dev3.oxono.Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Board {


    private Pawn[][] board;

    private Position x;

    private Position o;
    public static final int BOARD_SIZE = 6;
    public Board() {

        this.board = new Pawn[BOARD_SIZE][BOARD_SIZE];
        this.setStartTotem();
    }

    //public Pawn[][] getBoard() {
    //return board;
    //}

    public void setBoard(Pawn[][] board) {
        this.board = board;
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

    public void setStartTotem() {
        this.board[(BOARD_SIZE - 1) / 2][(BOARD_SIZE - 1) / 2] = new Totem(Symbol.O);
        this.board[((BOARD_SIZE - 1) / 2) + 1][((BOARD_SIZE - 1) / 2) + 1] = new Totem(Symbol.X);
        this.setO(new Position((BOARD_SIZE - 1) / 2, (BOARD_SIZE - 1) / 2));
        this.setX(new Position(((BOARD_SIZE - 1) / 2) + 1, ((BOARD_SIZE - 1) / 2) + 1));
    }

    public Pawn getPawnAt(Position position) {
        int row = position.getX();
        int col = position.getY();
        checkRowCol(row, col);
        if (this.board[row][col] != null) {
            return this.board[row][col];
        }
        return null;
    }

    public void checkRowCol(int row, int col) {
        if (row < 0 || row >= BOARD_SIZE) {
            throw new IllegalArgumentException("Invalid row : " + row);
        }
        if (col < 0 || col >= BOARD_SIZE) {
            throw new IllegalArgumentException("Invalid col : " + col);
        }
    }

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

    /*private Position getTokenPosition(Token token) {
        Symbol symbolToken = token.getSymbol();
        if (symbolToken == Symbol.O) {
            return this.o; // Retourne directement la position de O
        } else if (symbolToken == Symbol.X) {
            return this.x; // Retourne directement la position de X
        }
        throw new IllegalArgumentException("Invalide totem Symbol : " + symbolToken);
    }*/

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
            this.board[this.o.getX()][this.o.getY()] = totem;
        }
    }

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

    public void insert(Token token, Position p) {
        this.board[p.getX()][p.getY()] = token;
    }
    public void remove(Position p){
        board[p.getX()][p.getY()] = null;
    }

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

    public boolean isInside(Position p){
        int x = p.getX();
        int y = p.getY();
        return x < BOARD_SIZE && x >= 0 && y < BOARD_SIZE && y >= 0;

    }
}