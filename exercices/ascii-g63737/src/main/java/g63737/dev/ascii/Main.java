package g63737.dev.ascii;

import g63737.dev.ascii.controller.AsciiController.Controller;
import g63737.dev.ascii.model.AsciiPaint;
import g63737.dev.ascii.model.Drawing;
import g63737.dev.ascii.view.AsciiView;

public class Main {
    public static void main(String[] args) {
        AsciiPaint paint = new AsciiPaint(new Drawing(50,50));
        AsciiView view = new AsciiView(paint);
        Controller jeux = new Controller(view,paint);
        jeux.start();
    }
}
