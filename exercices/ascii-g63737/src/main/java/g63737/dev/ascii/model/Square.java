package g63737.dev.ascii.model;

public class Square extends Rectangle{

    public Square(double side, Point upperLeft, char color) {
        super(side, side, upperLeft, color);
    }

    @Override
    public String toString() {
        return "Square"+
                "width=" + getWidth() +
                ", height=" + getHeight() +
                ", upperLeft=" + getUpperLeft() +
                '}';
    }
}
