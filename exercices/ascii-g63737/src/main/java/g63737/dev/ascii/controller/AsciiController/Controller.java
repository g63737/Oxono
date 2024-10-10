package g63737.dev.ascii.controller.AsciiController;

import g63737.dev.ascii.model.AsciiPaint;

import javax.swing.text.View;
import java.util.Scanner;

public class Controller {

    private View view;
    private AsciiPaint asciiPaint;

    public Controller(View view, AsciiPaint asciiPaint) {
        this.view = view;
        this.asciiPaint = asciiPaint;
    }



    public void start(){
        Scanner enter = new Scanner(System.in);

        boolean game = true;

        while(game){

            System.out.print("Entrer la commande : ");
            String commande = enter.nextLine();
            String[] commandeTab = commande.split(" ");

            if(commandeTab[0].equals("Circle")){
                asciiPaint.addCircle(Double.parseDouble(commandeTab[1]),
                        Double.parseDouble(commandeTab[2]),
                        Double.parseDouble(commandeTab[3]),
                        commandeTab[4].charAt(0));
            }
            if(commandeTab[0].equals("Rectangle")){
                asciiPaint.addRectangle(Double.parseDouble(commandeTab[1]),
                        Double.parseDouble(commandeTab[2]),
                        Double.parseDouble(commandeTab[3]),
                        Double.parseDouble(commandeTab[4]),
                        commandeTab[5].charAt(0));
            }
            if(commandeTab[0].equals("Square")){
                asciiPaint.addSquare(Double.parseDouble(commandeTab[1]),
                        Double.parseDouble(commandeTab[2]),
                        Double.parseDouble(commandeTab[3]),
                        commandeTab[4].charAt(0));
            }


        }


    }
}
