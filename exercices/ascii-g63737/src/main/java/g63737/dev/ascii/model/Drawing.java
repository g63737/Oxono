package g63737.dev.ascii.model;

import java.util.List;

public class Drawing {
    private int width;
    private int height;

    private List<Shape>shapes;

    void add (Shape shape){
        this.shapes.add(shape);
    }

    boolean remove(Shape shape){
        return this.shapes.remove(shape);
    }

    boolean remove(int index){
        this.shapes.remove(index);
        return true;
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
        return width;
    }

    int getHeight(){
        return height;
    }


}
