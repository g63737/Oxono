package g63737.dev.ascii.model;

import g63737.dev.ascii.util.Command;

public class ChangeColorCommand implements Command {

    private Drawing drawing;

    private int index;

    private char newColor;

    private char oldColor;



    public ChangeColorCommand(Drawing drawing, int index, char newColor) {
        this.drawing = drawing;
        this.index = index;
        this.newColor = newColor;
    }

    @Override
    public void execute() {
        oldColor = drawing.getShapeAt(index).getColor();
        this.drawing.getShapeAt(index).setColor(newColor);


    }

    @Override
    public void unexecute() {
        this.drawing.getShapeAt(index).setColor(oldColor);

    }
}
