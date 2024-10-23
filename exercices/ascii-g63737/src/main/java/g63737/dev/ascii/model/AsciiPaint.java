package g63737.dev.ascii.model;

import java.util.List;

public class AsciiPaint {

    private Drawing drawing;

    public AsciiPaint(Drawing drawing) {
        this.drawing = drawing;
    }

    public void addCircle(double centerX, double centerY, double radius, char color){
        this.drawing.add(new Circle(new Point(centerX,centerY),radius,color));

    }

    public void addRectangle(double upperLeftX, double upperLeftY, double width, double height, char color){
        this.drawing.add(new Rectangle(width,height,new Point(upperLeftX,upperLeftY),color));
    }
    public void addSquare(double upperLeftX,double upperLeftY, double side , char color){
        this.drawing.add(new Square(side,new Point(upperLeftX,upperLeftY),color));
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
        this.drawing.getShapeAt(index).setColor(color);
    }

    public void moveShape(int index, double dx, double dy){
        this.drawing.getShapeAt(index).move(dx,dy);
    }

    public void removeShape(int index){
        this.drawing.remove(index);
    }

    public void getList(){
        for (int i = 0; i < drawing.getShapes().size(); i++) {
            System.out.println(drawing.getShapes().get(i));
        }
    }
}
