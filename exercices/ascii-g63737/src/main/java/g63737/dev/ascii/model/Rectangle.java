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
        Point lowerRight = new Point(upperLeft.getX() + width, upperLeft.getY() - height);
        if (upperLeft.getX() <= p.getX() && p.getX() <= lowerRight.getX() && )


        if( lowerRight.getX() <= p.getX() && )

        //TODO
        return true;
    }

    public void move(double dx,double dy){
        this.upperLeft.move(dx,dy);
    }





}
