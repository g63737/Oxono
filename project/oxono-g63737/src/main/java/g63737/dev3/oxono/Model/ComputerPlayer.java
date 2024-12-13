package g63737.dev3.oxono.Model;

import g63737.dev3.oxono.Util.Strategy;

public class ComputerPlayer extends Player {

    private Strategy strategy;

    public ComputerPlayer(int token_O, int token_X, Color color, Strategy strategy) {
        super(token_O, token_X, color);
        this.strategy = strategy;
    }


    public Strategy getStrategy() {
        return strategy;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public Position posTotem(Board board, Totem totem) {
        return strategy.posTotem(board, totem);
    }

    public Position posToken(Board board, Symbol symbol) {
        return strategy.posToken(board, symbol);
    }

    public Totem randomTotem(Board board){
        return strategy.randomTotem(board);
    }
}
