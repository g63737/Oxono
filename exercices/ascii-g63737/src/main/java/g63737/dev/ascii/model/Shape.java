package g63737.dev.ascii.model;

public interface Shape {

    public boolean isInside(Point p);
    public void move(double dx,double dy);
    public void setColor(char color);
    public char getColor();

}
