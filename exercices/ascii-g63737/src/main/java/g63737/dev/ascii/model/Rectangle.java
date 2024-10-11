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
        int lowerRightX = (int) Math.round(upperLeft.getX() + width - 1);
        int lowerRightY = (int) Math.round(upperLeft.getY() + height - 1);
        return p.getX() >= upperLeft.getX() && p.getX() <= lowerRightX &&
                p.getY() >= upperLeft.getY() && p.getY() <= lowerRightY;
    }


    public void move(double dx,double dy){
        this.upperLeft.move(dx,dy);
    }

    public double getWidth() {
        return this.width;
    }

    public double getHeight() {
        return this.height;
    }

    public Point getUpperLeft() {
        return this.upperLeft;
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "width=" + width +
                ", height=" + height +
                ", upperLeft=" + upperLeft +
                '}';
    }
}
