package g63737.dev.ascii.model;

abstract class ColoredShape implements Shape{

    private char color;

    public ColoredShape(char color) {
        this.color = color;
    }

    @Override
    public void setColor(char color) {
        this.color = color;

    }

    @Override
    public char getColor() {
        return this.color;
    }
}
