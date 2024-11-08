package g63737.dev.ascii.model;

import java.util.ArrayList;
import java.util.List;

public class AsciiPaint {

    private CommandManager commandManager = new CommandManager();

    private ChangeColorCommand changeColorCommand;

    private DeleteCommand deleteCommand;

    private Drawing drawing;

    private Group group;

    public AsciiPaint(Drawing drawing) {
        this.drawing = drawing;
    }

    public void addCircle(double centerX, double centerY, double radius, char color){
        Circle circle = new Circle(new Point(centerX,centerY),radius,color);
        AddCommand addCommand= new AddCommand(this.drawing,circle);
        this.commandManager.doIt(addCommand);

    }

    public void addRectangle(double upperLeftX, double upperLeftY, double width, double height, char color){
        Rectangle rectangle = new Rectangle(width,height,new Point(upperLeftX,upperLeftY),color);
        AddCommand addCommand = new AddCommand(this.drawing,rectangle);
        this.commandManager.doIt(addCommand);

    }
    public void addSquare(double upperLeftX,double upperLeftY, double side , char color){
        Square square = new Square(side,new Point(upperLeftX,upperLeftY),color);
        AddCommand addCommand = new AddCommand(this.drawing,square);
        this.commandManager.doIt(addCommand);
    }

    public char getColorAt(double x , double y){
        Shape shape = drawing.getShapeAt(new Point(x, y));
        return shape == null ? ' ' : shape.getColor();
    }

    public int getWidth(){
        return this.drawing.getWidth();
    }

    public int getHeight(){
        return this.drawing.getHeight();
    }

    public void setColor(int index, char color){
        ChangeColorCommand changeColorCommand = new ChangeColorCommand(this.drawing,index,color);
        this.commandManager.doIt(changeColorCommand);
    }

    public void moveShape(int index, double dx, double dy){
        this.drawing.getShapeAt(index).move(dx,dy);
    }

    public void removeShape(int index){
        DeleteCommand deleteCommand = new DeleteCommand(this.drawing,index,this.drawing.getShapeAt(index));
        this.commandManager.doIt(deleteCommand);
    }

    public void getList(){
        for (int i = 0; i < drawing.getShapes().size(); i++) {
            System.out.println(drawing.getShapes().get(i));
        }
    }

    public void undo(){
        this.commandManager.undo();
    }

    public void redo(){
        this.commandManager.redo();
    }

    public void group(char color, List<Integer> shapeIndex){
        Group group = new Group(color);
        List<Shape> toRemove = new ArrayList<>();
        for (int index : shapeIndex) {
            Shape shape = this.drawing.getShapeAt(index);
            group.addShape(shape);
            toRemove.add(shape);
        }
        this.drawing.add(group);
        for (Shape sh : toRemove) {
            this.drawing.remove(sh);
        }
    }

    public void ungroup(Group group) {
        List<Shape> shapesToAdd = group.getShapes();
        for (Shape shape : shapesToAdd) {
            this.drawing.add(shape);
        }
        this.drawing.remove(group);
    }
}
