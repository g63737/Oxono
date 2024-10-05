package g63737.dev.ascii.model;

import java.util.ArrayList;
import java.util.List;

public class Drawing {
    private int width;
    private int height;

    private List<Shape>shapes;

    public Drawing(int width, int height) {
        this.width = width;
        this.height = height;
        this.shapes = new ArrayList<>();
    }

    void add (Shape shape){
        this.shapes.add(shape);
    }

    boolean remove(Shape shape){
        return this.shapes.remove(shape);
    }

    boolean remove(int index){
        if (index >= this.shapes.size() || index < 0){
            return false;
        }else{
            this.shapes.remove(index);
            return true;
        }
    }

    Shape getShapeAt(Point point){
        Shape shape = null;
        for(Shape s : shapes) {
            if (s.isInside(point)){
                shape = s;
            }
        }
        return shape;
    }

    Shape getShapeAt( int index ){
        return this.shapes.get(index);
    }

    int getWidth(){
        return this.width;
    }

    int getHeight(){
        return this.height;
    }

    public List<Shape> getShapes() {
        return this.shapes;
    }
}
