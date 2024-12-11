package g63737.dev3.oxono.Util;

import g63737.dev3.oxono.Model.*;

public interface Strategy {

    Totem randomTotem(Board board);
    Position moveTotem(Board board, Totem totem);

    Position insertToken(Board board, Symbol symbol);
}
