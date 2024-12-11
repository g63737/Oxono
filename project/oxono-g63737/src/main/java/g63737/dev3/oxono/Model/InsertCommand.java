package g63737.dev3.oxono.Model;

import g63737.dev3.oxono.Util.Command;

public class InsertCommand implements Command {

    private Board board;
    private Token token;

    private Symbol symbol;
    private Position position;

    private Player player;

    public InsertCommand(Board board, Token token, Symbol symbol, Position position,Player player) {
        this.board = board;
        this.token = token;
        this.symbol = symbol;
        this.position = position;
        this.player = player;
    }


    @Override
    public void execute() {
        board.insert(token, position);
        if (symbol == Symbol.X) {
            player.decreaseX(); // Appelle la méthode dans Player
        } else if (symbol == Symbol.O) {
            player.decreaseO(); // Appelle la méthode dans Player
        }
    }

    @Override
    public void unexecute() {
        board.remove(position);
        if(symbol == Symbol.X){
            player.increaseX();
        } else if (symbol == Symbol.O) {
            player.increaseO();
        }
    }
}
