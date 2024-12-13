package g63737.dev3.oxono.Util;

import g63737.dev3.oxono.Model.*;

public interface Strategy {

    Totem randomTotem(Board board);
    Position posTotem(Board board, Totem totem);

    Position posToken(Board board, Symbol symbol);
}
