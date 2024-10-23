package g63737.dev.ascii.model;

import g63737.dev.ascii.util.Command;

public class ChangeColorCommand implements Command {

    private Drawing drawing;

    private int index;

    private char newColor;

    private char oldColor;



    public ChangeColorCommand(Drawing drawing, int index, char newColor, char oldColor) {
        this.drawing = drawing;
        this.index = index;
        this.newColor = newColor;
        this.oldColor = oldColor;
    }

    @Override
    public void execute() {
        char color = drawing.getShapeAt(index).getColor();


    }

    @Override
    public void unexecute() {

    }
}
