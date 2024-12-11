package g63737.dev3.oxono.Model;

public class Token extends Pawn{

    private Color color;

    public Token(Symbol symbol, Color color) {
        super(symbol);
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
}
