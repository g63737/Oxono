package g63737.dev.ascii.model;

public class Rectangle extends ColoredShape{
    private double width;
    private double height;
    private Point upperLeft;

    public Rectangle(double width, double height, Point upperLeft, char color) {
        super(color);
        this.width = width;
        this.height = height;
        this.upperLeft = upperLeft;
    }

    public boolean isInside(Point p){
        Point lowerRight = new Point(upperLeft.getX() + width, upperLeft.getY() - height);
        return this.upperLeft.getX() <= p.getX() && p.getX() <= lowerRight.getX() && lowerRight.getY() <= p.getY() && p.getY() <= this.upperLeft.getY();
    }

    public void move(double dx,double dy){
        this.upperLeft.move(dx,dy);
    }





}
