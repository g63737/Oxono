package g63737.dev.ascii.model;

public class Circle extends ColoredShape{

    private double radius;
    private Point center;

    public Circle(Point center, double radius, char color) {
        super(color);
        if(radius <= 0){
            throw new IllegalArgumentException("impossible à calculer !");
        }
        this.center = center;
        this.radius = radius;
    }

    @Override
    public boolean isInside(Point p) {
        return (this.center.distanceTo(p) <= this.radius);
    }

    @Override
    public void move(double dx, double dy) {
        this.center.move(dx,dy);
    }

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                ", center=" + center +
                '}';
    }
}







