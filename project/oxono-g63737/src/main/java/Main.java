import Model.Board;
import Model.Game;
import Model.Player;

import java.util.Scanner;

public class Main {
    private static Game game;
    private static Scanner scanner;

    public static void main(String[] args) {

        boolean start = true;
        game = new Game();
        scanner = new Scanner(System.in);
        while(start){
            game.display();
            System.out.println("choisissez le totem que vous voulez bouger : o ou x");






        }
    }
}
