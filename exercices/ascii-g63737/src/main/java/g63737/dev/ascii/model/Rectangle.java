package g63737.dev.ascii.model;

public class Rectangle {
    private double width;
    private double height;
    private Point upperLeft;

    public Rectangle(double width, double height, Point upperLeft) {
        this.width = width;
        this.height = height;
        this.upperLeft = upperLeft;
    }

    public boolean isInside(Point p){
        //TODO
        return true;
    }

    public void move(double dx,double dy){
        this.upperLeft.move(dx,dy);
    }

    



}
