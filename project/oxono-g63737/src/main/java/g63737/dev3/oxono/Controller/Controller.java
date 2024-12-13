package g63737.dev3.oxono.Controller;

import g63737.dev3.oxono.Model.Color;
import g63737.dev3.oxono.Model.ComputerPlayer;
import g63737.dev3.oxono.Model.Game;
import g63737.dev3.oxono.View.OxonoConsoleView;

import java.util.Scanner;

public class Controller {
    private OxonoConsoleView view;
    private Game game;

    private static Scanner scanner;

    public Controller(OxonoConsoleView view, Game game) {
        this.view = view;
        this.game = game;

    }

    public void start() {
        boolean gameRunning = true;
        scanner = new Scanner(System.in);
        while (gameRunning) {
            System.out.println("-".repeat(70));
            view.display();
            // Afficher le joueur actuel
            System.out.println("C'est au tour de : " + game.getPlayer().getColor());
            if (game.getPlayer() instanceof ComputerPlayer computer && computer.getStrategy() != null) {
                this.game.computerTurn();
                System.out.println("L'ordinateur a joué !");
                System.out.println("Tokens restants - X : " + game.getPlayer().getToken_X() + ", O : " + game.getPlayer().getToken_O());
            } else {
                System.out.println("Tokens restants - X : " + game.getPlayer().getToken_X() + ", O : " + game.getPlayer().getToken_O());
                String chosenTotem;
                int row = 0, col = 0;
                do {
                    System.out.print("Choisissez le totem à bouger O/X, q pour abandonner ou Undo/Redo : ");
                    chosenTotem = scanner.nextLine();
                } while (!chosenTotem.equalsIgnoreCase("o")
                        && !chosenTotem.equalsIgnoreCase("x")
                        && !chosenTotem.equalsIgnoreCase("q")
                        && !chosenTotem.equalsIgnoreCase("undo")
                        && !chosenTotem.equalsIgnoreCase("redo")
                );
                if (chosenTotem.equalsIgnoreCase("q")) {
                    gameRunning = false;
                    System.out.println("Partie terminée par abandoner");
                    System.out.println("Le gagnant est : " + ((this.game.getPlayer().getColor() == Color.PINK) ? "Black" : "Pink"));
                } else if (chosenTotem.equalsIgnoreCase("undo")) {
                    game.undoMoveTotem();
                } else if (chosenTotem.equalsIgnoreCase("redo")) {
                    game.redoMoveTotem();

                    view.display();

                    System.out.print("Voulez vous undo/redo ou continuez ? : ");
                    String undoRedoTotem;
                    undoRedoTotem = scanner.nextLine();
                    if (undoRedoTotem.equalsIgnoreCase("undo")) {
                        game.undoInsertToken();
                    } else if (undoRedoTotem.equalsIgnoreCase("redo")) {
                        game.redoInsertToken();
                    } else {
                        view.display();
                        boolean inserted = false;
                        while (!inserted) {
                            do { //tant que les coordonnées sont pas dans le plateau :
                                System.out.print("Entrez la ligne pour insérer le token " + chosenTotem + " : ");
                                row = scanner.nextInt();
                                System.out.print("Entrez la colonne pour insérer le token : ");
                                col = scanner.nextInt();
                            } while (row < 0 || row > game.getSize() || col < 0 || col > game.getSize());
                            inserted = game.insert(game.findTotem(chosenTotem).getSymbol(), row, col);
                        }
                    }
                }
                else {
                    boolean moved = false;
                    while (!moved) {
                        do { //tant que les coordonnées sont pas dans le plateau :
                            System.out.print("Entrez la ligne pour déplacer le totem " + chosenTotem + " : ");
                            row = scanner.nextInt();
                            System.out.print("Entrez la colonne pour déplacer le totem choisi : ");
                            col = scanner.nextInt();
                        }
                        while (row < 0 || row > game.getSize() || col < 0 || col > game.getSize());
                        moved = game.move(game.findTotem(chosenTotem), row, col);
                    }
                    scanner.nextLine();
                    view.display();
                    System.out.print("Voulez vous undo/redo ou continuez ? : ");
                    String undoRedoTotem;
                    undoRedoTotem = scanner.nextLine();
                    if (undoRedoTotem.equalsIgnoreCase("undo")) {
                        game.undoInsertToken();
                    } else if (undoRedoTotem.equalsIgnoreCase("redo")) {
                        game.redoInsertToken();
                    } else {
                        view.display();
                        boolean inserted = false;
                        while (!inserted) {
                            do { //tant que les coordonnées sont pas dans le plateau :
                                System.out.print("Entrez la ligne pour insérer le token " + chosenTotem + " : ");
                                row = scanner.nextInt();
                                System.out.print("Entrez la colonne pour insérer le token : ");
                                col = scanner.nextInt();
                            } while (row < 0 || row > game.getSize() || col < 0 || col > game.getSize());
                            inserted = game.insert(game.findTotem(chosenTotem).getSymbol(), row, col);
                        }
                    }
                    scanner.nextLine();
                    view.display();
                }
                if (game.winRow(row) || game.winCol(col)) {
                    gameRunning = false;
                    System.out.println("Le joueur gagnant est : " + game.getPlayer());
                }
                if (game.draw()) {
                    gameRunning = false;
                    System.out.println("Match nul, personne ne gagne");
                }
            }
        }
    }
}

