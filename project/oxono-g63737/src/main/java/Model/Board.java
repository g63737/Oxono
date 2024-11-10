package Model;

public class Board {

    private Pawn [][] board;

    private Position x;

    private Position o;
    public static final int BOARD_SIZE = 6;
    private final String RESET = "\u001B[0m";
    private final String PINK = "\u001B[35m";
    private final String BLACK = "\u001B[30m";
    private final String BLUE = "\u001B[34m";

    public Board() {
        this.board = new Pawn [BOARD_SIZE][BOARD_SIZE];
    }

    public Pawn[][] getBoard() {
        return board;
    }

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

    public void display(){
        for (int i = 0; i < this.board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                Pawn pawn = getPawnAt(new Position(i,j));
                if ( pawn == null){
                    System.out.print(". ");
                }
                else if ( pawn instanceof Token ){
                    Color color = ((Token) pawn).getColor();
                    if (color == Color.PINK){
                        System.out.print(PINK + pawn.getSymbol() + RESET + " ");
                    }
                    if (color == Color.BLACK){
                        System.out.print(BLACK + pawn.getSymbol() + RESET + " ");
                    }

                }else{
                    System.out.print(BLUE + pawn.getSymbol() + RESET + " ");
                }
            }
            System.out.println();
        }

    }



    public boolean isEmpty(Position p){
         int posX = p.getX();
         int posY = p.getY();

        return board[posX][posY] == null;

    }

    public void move(Totem totem, Position p){
        Symbol totemSymbol = totem.getSymbol();
        if(totemSymbol == Symbol.O){
            this.board[p.getX()][p.getY()] = totem;
            this.board[this.o.getX()][this.o.getY()] = null;
            this.o.setX(p.getX());
            this.o.setY(p.getY());
        }
        else if(totemSymbol == Symbol.X){
            this.board[p.getX()][p.getY()] = totem;
            this.board[this.x.getX()][this.x.getY()] = null;
            this.x.setX(p.getX());
            this.x.setY(p.getY());
        }
    }

    public void insert(Token token, Position p){
        this.board[p.getX()][p.getY()] = token;
    }







}
