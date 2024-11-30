package Util;

import Model.*;

public interface Strategy {

    Totem randomTotem(Board board);
    Position moveTotem(Board board, Totem totem);

    Position insertToken(Board board, Symbol symbol);
}
