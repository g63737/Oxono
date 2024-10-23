package g63737.dev.ascii.model;

import g63737.dev.ascii.util.Command;

public class DeleteCommand implements Command {

    Drawing drawing;

    int index;

    Shape shape;

    public DeleteCommand(Drawing drawing, int index, Shape shape) {
        this.drawing = drawing;
        this.index = index;
        this.shape = shape;
    }

    @Override
    public void execute() {
        shape = drawing.getShapeAt(index);
        drawing.remove(shape);

    }

    @Override
    public void unexecute() {
        drawing.add(shape);
    }
}
