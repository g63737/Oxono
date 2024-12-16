package g63737.dev3.oxono.Model;

import g63737.dev3.oxono.Util.Strategy;

import java.util.List;
import java.util.Random;

/**
 * Implements a random decision-making strategy for the game.
 *
 * The {@link RandomStrategy} class selects moves at random from a list of valid options.
 * This strategy is useful for simulating unpredictable computer players or testing the game logic.
 */
public class RandomStrategy implements Strategy {

    private Random random = new Random();
    /**
     * Selects a random valid position to place the given totem.
     *
     * @param board The current game board.
     * @param totem The totem to be placed.
     * @return A randomly selected valid position for the totem.
     */

    @Override
    public Position posTotem(Board board, Totem totem) {
        List<Position> positions = board.getValidMoves(totem);
        return positions.get(random.nextInt(positions.size()));
    }
    /**
     * Selects a random valid position to insert a token with the specified symbol.
     *
     * @param board The current game board.
     * @param symbol The symbol of the token to be placed ('O' or 'X').
     * @return A randomly selected valid position for the token.
     */

    @Override
    public Position posToken(Board board, Symbol symbol) {
        List<Position> positions = board.getValidInserts(symbol);
        return positions.get(random.nextInt(positions.size()));
    }
    /**
     * Chooses a random totem from the board.
     *
     * @param board The current game board.
     * @return A randomly selected totem (either 'O' or 'X').
     */

    @Override
    public Totem randomTotem(Board board){
        Symbol totemSymbol = random.nextBoolean() ? Symbol.O : Symbol.X;
        return board.findTotem(totemSymbol.toString());
    }
}
