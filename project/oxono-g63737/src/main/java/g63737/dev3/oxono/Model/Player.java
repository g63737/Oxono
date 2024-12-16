package g63737.dev3.oxono.Model;

import g63737.dev3.oxono.Util.Strategy;

public class Player {

    private int token_O;
    private int token_X;

    private Color color;

    //private Strategy strategy;

    public Player(int token_O, int token_X, Color color) {
        this.token_O = token_O;
        this.token_X = token_X;
        this.color = color;
    }

    public int getToken_O() {
        return token_O;
    }

    public int getToken_X() {
        return token_X;
    }
    public Color getColor() {
        return color;
    }

    /*public Strategy getStrategy() {
        return strategy;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public Position moveTotem(Board board, Totem totem) {
        return strategy.moveTotem(board, totem);
    }

    public Position insertToken(Board board, Symbol symbol) {
        return strategy.insertToken(board, symbol);
    }

    public Totem randomTotem(Board board){
        return strategy.randomTotem(board);
    }*/

    public boolean hasTokenO() {
        return this.token_O > 0;
    }

    public boolean hasTokenX() {
        return this.token_X > 0;
    }

    int decreaseX(){
        if(this.token_X < 0){
            throw new IllegalStateException("You don't have any X token left");
        }
        this.token_X = this.token_X - 1;
        return this.token_X;
    }

    int decreaseO(){
        if(this.token_O < 0){
            throw new IllegalStateException("You don't have any O token left");
        }
        this.token_O = this.token_O - 1;
        return this.token_O;
    }

    int increaseO(){
        return ++token_O;
    }
    int increaseX(){
        return ++token_X;
    }

    @Override
    public String toString() {
        return "Player{" +
                ", color=" + color +
                '}';
    }
}
