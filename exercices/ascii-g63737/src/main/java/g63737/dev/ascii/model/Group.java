package g63737.dev.ascii.model;

import java.util.ArrayList;
import java.util.List;

public class Group extends ColoredShape {

    private List<Shape> shapes;

    public Group(char color) {
        super(color);
        shapes = new ArrayList<>();
    }


    @Override
    public boolean isInside(Point p) {
        for (Shape shape : shapes) {
            if (shape.isInside(p)) {
                return true;

            }
        }
        return false;
    }

    @Override
    public void move(double dx, double dy) {
        for (Shape shape : shapes) {
            shape.move(dx, dy);
        }
    }

    void addShape(Shape shape){
        shapes.add(shape);
    }

    List<Shape> getShapes(){
        return shapes;
    }
}





