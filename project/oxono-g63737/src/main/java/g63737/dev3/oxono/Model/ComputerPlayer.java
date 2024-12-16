package g63737.dev3.oxono.Model;

import g63737.dev3.oxono.Util.Strategy;

public class ComputerPlayer extends Player {

    private Strategy strategy;
    /**
     * Constructs a new {@link ComputerPlayer} with the specified token counts, color, and strategy.
     *
     * @param token_O The number of 'O' tokens for the player.
     * @param token_X The number of 'X' tokens for the player.
     * @param color The color representing the player.
     * @param strategy The strategy used by the computer player to make decisions.
     */

    public ComputerPlayer(int token_O, int token_X, Color color, Strategy strategy) {
        super(token_O, token_X, color);
        this.strategy = strategy;
    }
    /**
     * Returns the strategy used by the computer player.
     *
     * @return The strategy associated with this computer player.
     */
    public Strategy getStrategy() {
        return strategy;
    }

    /**
     * Determines the position to place a totem based on the strategy.
     *
     * @param board The current state of the game board.
     * @param totem The totem to be placed on the board.
     * @return The position on the board where the totem should be placed.
     */
    public Position posTotem(Board board, Totem totem) {
        return strategy.posTotem(board, totem);
    }

    /**
     * Determines the position to place a token based on the strategy.
     *
     * @param board The current state of the game board.
     * @param symbol The symbol representing the token ('O' or 'X').
     * @return The position on the board where the token should be placed.
     */
    public Position posToken(Board board, Symbol symbol) {
        return strategy.posToken(board, symbol);
    }

    /**
     * Returns a random totem based on the strategy.
     *
     * @param board The current state of the game board.
     * @return A randomly selected totem according to the strategy.
     */
    public Totem randomTotem(Board board){
        return strategy.randomTotem(board);
    }
}
