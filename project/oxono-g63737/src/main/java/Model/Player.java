package Model;

public class Player {

    private int token_O;
    private int token_X;

    private Color color;

    public Player(int token_O, int token_X, Color color) {
        this.token_O = token_O;
        this.token_X = token_X;
        this.color = color;
    }

    public int getToken_O() {
        return token_O;
    }

    public void setToken_O(int token_O) {
        this.token_O = token_O;
    }

    public int getToken_X() {
        return token_X;
    }

    public void setToken_X(int token_X) {
        this.token_X = token_X;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    int decreaseX(){
        if(this.token_X < 0){
            throw new IllegalStateException("You don't have any X token left");
        }
        this.token_X = this.token_X - 1;
        return this.token_X;
    }

    int decreaseO(){
        if(this.token_O < 0){
            throw new IllegalStateException("You don't have any O token left");
        }
        this.token_O = this.token_O - 1;
        return this.token_O;
    }

    int increaseO(){
        return ++token_O;
    }
    int increaseX(){
        return ++token_X;
    }
}
