package g63737.dev.ascii.view;

import g63737.dev.ascii.model.AsciiPaint;
import g63737.dev.ascii.model.Drawing;

import javax.swing.text.View;

public class AsciiView {

    private AsciiPaint paint;
    public AsciiView(AsciiPaint paint) {
        this.paint = paint;
    }

    public void display(){
        for (int i = 0; i < paint.getWidth(); i++) {
            for (int j = 0; j < paint.getHeight(); j++) {
                System.out.print(paint.getColorAt(i,j));
            }
            System.out.println();
        }
    }

    /*public static void main(String[] args) {
        AsciiPaint paint = new AsciiPaint(new Drawing(30,30));
        AsciiView view = new AsciiView(paint);
        //paint.addSquare(1, 1, 3, 'j');
        //paint.addRectangle(2, 4, 5, 3, 'c');
        //paint.addCircle(14,14,3,'c');
        view.display();
    }*/
}


