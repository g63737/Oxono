package g63737.dev3.oxono.Model;

import g63737.dev3.oxono.Util.Strategy;

import java.util.List;
import java.util.Random;

public class RandomStrategy implements Strategy {

    private Random random = new Random();

    @Override
    public Position moveTotem(Board board, Totem totem) {
        List<Position> positions = board.getValidMoves(totem);
        return positions.get(random.nextInt(positions.size()));
    }

    @Override
    public Position insertToken(Board board, Symbol symbol) {
        List<Position> positions = board.getValidInserts(symbol);
        return positions.get(random.nextInt(positions.size()));
    }

    @Override
    public Totem randomTotem(Board board){
        Symbol totemSymbol = random.nextBoolean() ? Symbol.O : Symbol.X;
        return board.findTotem(totemSymbol.toString());
    }
}
