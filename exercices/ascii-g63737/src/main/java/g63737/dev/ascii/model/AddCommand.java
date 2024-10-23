package g63737.dev.ascii.model;

import g63737.dev.ascii.util.Command;

public class AddCommand implements Command {

    private Drawing drawing;

    private Shape shape;

    public AddCommand(Drawing drawing, Shape shape) {
        this.drawing = drawing;
        this.shape = shape;
    }

    @Override
    public void execute() {
       drawing.add(shape);
    }

    @Override
    public void unexecute() {
        drawing.remove(shape);
    }
}
