package g63737.dev3.oxono.Model;

/**
 * Represents a totem in the game.
 *
 * The {@link Totem} class extends {@link Pawn} and is used to denote a special piece
 * on the game board. A totem is associated with a specific symbol ('X' or 'O') and
 * serves a unique role in the game mechanics.
 */

public class Totem extends Pawn {

    /**
     * Constructs a new {@link Totem} with the specified symbol.
     *
     * @param symbol The symbol ('X' or 'O') associated with this totem.
     */

    public Totem(Symbol symbol) {
        super(symbol);
    }

}
