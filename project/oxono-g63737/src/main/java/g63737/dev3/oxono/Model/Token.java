package g63737.dev3.oxono.Model;

/**
 * Represents a token in the game.
 *
 * The {@link Token} class extends {@link Pawn} and adds an additional property,
 * the {@link Color}, to distinguish tokens by color. Each token is associated with
 * a symbol ('X' or 'O') and a color (e.g., PINK or BLACK).
 */

public class Token extends Pawn{

    private Color color;
    /**
     * Constructs a new {@link Token} with the specified symbol and color.
     *
     * @param symbol The symbol ('X' or 'O') associated with this token.
     * @param color The color of this token.
     */

    public Token(Symbol symbol, Color color) {
        super(symbol);
        this.color = color;
    }
    /**
     * Returns the color of the token.
     *
     * @return The {@link Color} associated with this token.
     */

    public Color getColor() {
        return color;
    }
}
