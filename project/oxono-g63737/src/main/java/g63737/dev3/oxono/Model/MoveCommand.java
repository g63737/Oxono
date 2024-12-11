package g63737.dev3.oxono.Model;

import g63737.dev3.oxono.Util.Command;

public class MoveCommand implements Command {

    private Board board;
    private Position position;
    private Position prevPosition;

    private Totem totem;

    public MoveCommand(Board board, Position position, Totem totem, int row, int col) {
        this.board = board;
        this.position = position;
        this.totem = totem;
        this.prevPosition = new Position(row,col);
    }

    @Override
    public void execute() {
        board.move(totem, position);
    }

    @Override
    public void unexecute() {
        board.move(totem, prevPosition);
    }
}
