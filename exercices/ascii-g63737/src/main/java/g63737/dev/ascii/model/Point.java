package g63737.dev.ascii.model;

public class Point {

    private double x;
    private double y;

    public Point() {
        this(0,0);
    }
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double getX() {return this.x;}
    public double getY() {return this.y;}

    public void move(double dx, double dy) {
        x += dx;
        y += dy;
    }

    public double distanceTo(Point p1){
        double distanceX = p1.x - this.x;
        double distanceY =p1.y - this.y;
        double distanceSquared = Math.pow(distanceX, 2) + Math.pow(distanceY, 2);
        return Math.sqrt(distanceSquared);
    }


    @Override
    public String toString() {
        return "("+x+", "+y+")";
    }
}

class TestPoint {
    public static void main(String args[]) {
        Point p = new Point();
        Point w = new Point();
        System.out.println(p);
        System.out.println(w);
        p.move(2,2);
        w.move(5,6);
        System.out.println(p);
        System.out.println(w);
        System.out.println(w.distanceTo(p));

    }

}
