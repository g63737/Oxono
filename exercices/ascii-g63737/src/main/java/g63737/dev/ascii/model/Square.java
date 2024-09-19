package g63737.dev.ascii.model;

public class Square extends Rectangle{

    char color;

    public Square(double width, double height, Point upperLeft, char color) {
        super(width, height, upperLeft);
        this.color = color;
    }
}
