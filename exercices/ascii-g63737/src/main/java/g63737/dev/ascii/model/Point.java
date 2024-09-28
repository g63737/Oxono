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
        double distance = Math.pow(2,this.getX()- p1.getX()) + Math.pow(2,this.getY()- p1.getY());
        return Math.sqrt(distance);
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
