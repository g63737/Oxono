package Model;

import java.util.ArrayList;
import java.util.List;

public class Board {


    private Pawn[][] board;

    private Position x;

    private Position o;
    public static final int BOARD_SIZE = 6;
    private final String RESET = "\u001B[0m";
    private final String PINK = "\u001B[35m";
    private final String BLACK = "\u001B[30m";
    private final String BLUE = "\u001B[34m";

    public Board() {
        this.board = new Pawn[BOARD_SIZE][BOARD_SIZE];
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

    public void setStartTotem() { //normalement il faut le générer aléatoirement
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

    public void display() {
        for (int i = 0; i < this.board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                Pawn pawn = getPawnAt(new Position(i, j));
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

    public boolean isEmpty(Position p) {
        int posX = p.getX();
        int posY = p.getY();

        return board[posX][posY] == null;

    }

    public void move(Totem totem, Position p) {
        Symbol totemSymbol = totem.getSymbol();
        if (totemSymbol == Symbol.O) {
            this.board[p.getX()][p.getY()] = totem;
            this.board[this.o.getX()][this.o.getY()] = null;
            this.o.setX(p.getX());
            this.o.setY(p.getY());
        } else if (totemSymbol == Symbol.X) {
            this.board[p.getX()][p.getY()] = totem;
            this.board[this.x.getX()][this.x.getY()] = null;
            this.x.setX(p.getX());
            this.x.setY(p.getY());
        }
    }

    public boolean isValidMove(Totem totem, Position p) {
        Symbol symbolTotem = totem.getSymbol();
        List<Position> positionsValid = new ArrayList<>();
        int totemRow = -1;
        int totemCol = -1;
        if (symbolTotem == Symbol.O) {
            totemCol = this.o.getY();
            totemRow = this.o.getX();
        } else if (symbolTotem == Symbol.X) {
            totemCol = this.x.getY();
            totemRow = this.x.getX();
        }
        rightDirection(totemRow, totemCol, positionsValid);
        leftDirection(totemRow, totemCol, positionsValid);
        upDirection(totemRow, totemCol, positionsValid);
        downDirection(totemRow, totemCol, positionsValid);

        if (positionsValid.isEmpty()) {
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

    private void rightDirection(int totemRow, int totemCol, List<Position> positions) {
        int nextCol = totemCol + 1;
        if (/*totemRow >= 0 && totemRow < BOARD_SIZE &&*/ nextCol >= 0 && nextCol < BOARD_SIZE) {
            if (isEmpty(new Position(totemRow, nextCol))) {
                while (isEmpty(new Position(totemRow, nextCol)) && nextCol >= 0 && nextCol < BOARD_SIZE) {
                    positions.add(new Position(totemRow, nextCol));
                    nextCol += 1;
                }
            } else {
                while (!isEmpty(new Position(totemRow, nextCol)) && nextCol >= 0 && nextCol < BOARD_SIZE) {
                    nextCol += 1;
                }
                if (isEmpty(new Position(totemRow, nextCol)) && nextCol >= 0 && nextCol < BOARD_SIZE) {
                    positions.add(new Position(totemRow, nextCol));
                }
            }
        }

    }

    private void leftDirection(int totemRow, int totemCol, List<Position> positions) {
        int prevCol = totemCol - 1;
        if (/*totemRow >= 0 && totemRow < BOARD_SIZE &&*/ prevCol >= 0 && prevCol < BOARD_SIZE) {
            if (isEmpty(new Position(totemRow, prevCol))) {
                while (isEmpty(new Position(totemRow, prevCol)) && prevCol >= 0 && prevCol < BOARD_SIZE) {
                    positions.add(new Position(totemRow, prevCol));
                    prevCol -= 1;
                }
            } else {
                while (!isEmpty(new Position(totemRow, prevCol)) && prevCol >= 0 && prevCol < BOARD_SIZE) {
                    prevCol -= 1;
                }
                if (isEmpty(new Position(totemRow, prevCol)) && prevCol >= 0 && prevCol < BOARD_SIZE) {
                    positions.add(new Position(totemRow, prevCol));
                }
            }
        }
    }
    private void upDirection(int totemRow, int totemCol, List<Position> positions) {
        int prevRow = totemRow - 1;
        if (/*totemRow >= 0 && totemRow < BOARD_SIZE &&*/ prevRow >= 0 && prevRow < BOARD_SIZE) {
            if (isEmpty(new Position(prevRow, totemCol))) {
                while (isEmpty(new Position(prevRow, totemCol)) && prevRow >= 0 && prevRow < BOARD_SIZE) {
                    positions.add(new Position(prevRow, totemCol));
                    prevRow -= 1;
                }
            } else {
                while (!isEmpty(new Position(prevRow, totemCol)) && prevRow >= 0 && prevRow < BOARD_SIZE) {
                    prevRow -= 1;
                }
                if (isEmpty(new Position(prevRow, totemCol)) && prevRow >= 0 && prevRow < BOARD_SIZE) {
                    positions.add(new Position(prevRow, totemCol));
                }
            }
        }
    }
    private void downDirection(int totemRow, int totemCol, List<Position> positions) {
        int nextRow = totemRow + 1;
        if (/*totemRow >= 0 && totemRow < BOARD_SIZE &&*/ nextRow >= 0 && nextRow < BOARD_SIZE) {
            if (isEmpty(new Position(nextRow, totemCol))) {
                while (isEmpty(new Position(nextRow, totemCol)) && nextRow >= 0 && nextRow < BOARD_SIZE) {
                    positions.add(new Position(nextRow, totemCol));
                    nextRow += 1;
                }
            } else {
                while (!isEmpty(new Position(nextRow, totemCol)) && nextRow >= 0 && nextRow < BOARD_SIZE) {
                    nextRow += 1;
                }
                if (isEmpty(new Position(nextRow, totemCol)) && nextRow >= 0 && nextRow < BOARD_SIZE) {
                    positions.add(new Position(nextRow, totemCol));
                }
            }
        }
    }

    public void insert(Token token, Position p) {
        this.board[p.getX()][p.getY()] = token;
    }

    public boolean isValidInsert(Token token, Position p){
        List<Position> positionsValid = new ArrayList<>();
        Symbol symbolToken = token.getSymbol();
        int tokenRow = -1;
        int tokenCol = -1;
        if (symbolToken == Symbol.O) {
            tokenCol = this.o.getY();
            tokenRow = this.o.getX();
        } else if (symbolToken== Symbol.X) {
            tokenCol = this.x.getY();
            tokenRow = this.x.getX();
        }
        if(isEmpty(new Position(tokenRow,tokenCol + 1))){
            positionsValid.add(new Position(tokenRow,tokenCol +1));
        }
        if(isEmpty(new Position(tokenRow,tokenRow -1))){
            positionsValid.add(new Position(tokenRow,tokenRow -1));
        }
        if (isEmpty(new Position(tokenRow -1,tokenCol))){
            positionsValid.add(new Position(tokenRow -1,tokenCol));

        }
        if(isEmpty(new Position(tokenRow + 1,tokenCol))){
            positionsValid.add(new Position(tokenRow + 1, tokenCol));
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
    public boolean isFull() {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (!this.isEmpty(new Position(row, col))) {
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