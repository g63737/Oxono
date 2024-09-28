package g63737.dev.ascii.model;

public interface Shape {

    boolean isInside(Point p);
    void move(double dx,double dy);
    void setColor(char color);
    char getColor();

}
