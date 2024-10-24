package g63737.dev.ascii.controller.AsciiController;

import g63737.dev.ascii.model.AsciiPaint;
import g63737.dev.ascii.view.AsciiView;

import javax.swing.text.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Controller {

    private AsciiView view;
    private AsciiPaint asciiPaint;


    public Controller(AsciiView view, AsciiPaint asciiPaint) {
        this.view = view;
        this.asciiPaint = asciiPaint;
    }



    public void start(){
        Scanner enter = new Scanner(System.in);

        boolean game = true;

        while(game){

            System.out.print("Entrer la commande : ");
            String commande = enter.nextLine();
            boolean valide = isValid(commande);
            if (valide) {
                String[] commandeTab = commande.split(" ");
                if (commandeTab[0].equals("add")) {
                    if (commandeTab[1].equals("circle")) {
                        asciiPaint.addCircle(Double.parseDouble(commandeTab[2]),
                                Double.parseDouble(commandeTab[3]),
                                Double.parseDouble(commandeTab[4]),
                                commandeTab[5].charAt(0));
                    }
                    if (commandeTab[1].equals("rectangle")) {
                        asciiPaint.addRectangle(Double.parseDouble(commandeTab[2]),
                                Double.parseDouble(commandeTab[3]),
                                Double.parseDouble(commandeTab[4]),
                                Double.parseDouble(commandeTab[5]),
                                commandeTab[6].charAt(0));
                    }
                    if (commandeTab[1].equals("square")) {
                        asciiPaint.addSquare(Double.parseDouble(commandeTab[2]),
                                Double.parseDouble(commandeTab[3]),
                                Double.parseDouble(commandeTab[4]),
                                commandeTab[5].charAt(0));
                    }
                }
                if (commandeTab[0].equals("show")) {
                    view.display();
                }
                if (commandeTab[0].equals("list")) {
                    asciiPaint.getList();
                }
                if (commandeTab[0].equals("move")) {
                    asciiPaint.moveShape(Integer.parseInt(commandeTab[1]),
                            Double.parseDouble(commandeTab[2]),
                            Double.parseDouble(commandeTab[3]));
                }
                if (commandeTab[0].equals("color")) {
                    asciiPaint.setColor(Integer.parseInt(commandeTab[1]),
                            commandeTab[2].charAt(0));
                }
                if (commandeTab[0].equals("delete")) {
                    asciiPaint.removeShape(Integer.parseInt(commandeTab[1]));
                }
                if (commandeTab[0].equals("q")) {
                    game = false;
                }
                if (commandeTab[0].equals("undo")){
                    asciiPaint.undo();
                }
                if(commandeTab[0].equals("redo")){
                    asciiPaint.redo();
                }
                if (commandeTab[0].equals("group")){
                    char color = commandeTab[commandeTab.length-1].charAt(0);
                    List shapeIndex = new ArrayList<>();
                    for (int i = 1; i < commandeTab.length - 1; i++) {
                        shapeIndex.add(Integer.parseInt(commandeTab[i]));
                    }
                    this.asciiPaint.group(color, shapeIndex);
                }
                             
            }

        }

    }
    public static boolean isValid(String commande) {
        String regex = "^(add (square|circle|rectangle) " +
                "[-]?\\d+ [-]?\\d+ \\d+( \\d+)? [a-zA-Z]" +
                "|show|list|group (\\d+ )*\\d+ [a-zA-Z]|q|undo|redo|move \\d+ [-]?\\d+ [-]?\\d+|color \\d+" +
                "[a-zA-Z]|delete \\d+)\s*$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(commande);
        return matcher.matches();
    }
}
