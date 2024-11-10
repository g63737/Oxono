package Model;

public abstract class Pawn {

    private Symbol symbol ;

    public Pawn(Symbol symbol) {
        this.symbol = symbol;
    }

    public Symbol getSymbol() {
        return symbol;
    }

}
