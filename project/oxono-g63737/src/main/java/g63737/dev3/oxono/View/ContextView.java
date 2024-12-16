package g63737.dev3.oxono.View;

import g63737.dev3.oxono.Model.Color;
import g63737.dev3.oxono.Model.Game;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;

public class ContextView extends VBox {

    private Label whichPlayer;
    private Label tokensLeftHuman;
    private Label tokensLeftComputer;
    private Label freeCells;
    private Label winGame;

    public ContextView() {
        // Initialisation des labels
        whichPlayer = createStyledLabel();
        tokensLeftHuman = createStyledLabel();
        tokensLeftComputer = createStyledLabel();
        freeCells = createStyledLabel();
        winGame = createStyledLabel();

        // Ajouter les labels au conteneur VBox
        getChildren().addAll(whichPlayer, tokensLeftHuman, tokensLeftComputer, freeCells);

        // Styliser la VBox
        this.setSpacing(15); // Espacement entre les labels
        this.setAlignment(Pos.TOP_CENTER); // Aligner les informations au centre en haut
        this.setStyle("-fx-background-color: #2c3e50; -fx-padding: 20px; -fx-border-color: #ecf0f1; -fx-border-width: 2px; -fx-border-radius: 10px; -fx-background-radius: 10px;");
    }

    // Méthode pour créer un label stylisé
    private Label createStyledLabel() {
        Label label = new Label();
        label.setStyle(
                "-fx-font-size: 16px; " +                // Taille de police
                        "-fx-font-family: 'Arial', sans-serif; " + // Typographie élégante
                        "-fx-text-fill: #ecf0f1; " +             // Couleur de texte blanche/gris clair
                        "-fx-padding: 10px;"                    // Espacement interne pour chaque label
        );
        return label;
    }

    // Méthode pour mettre à jour les informations affichées
    void updateView(Game game) {
        whichPlayer.setText("Turn of the player : " + game.getPlayer());
        tokensLeftHuman.setText("Pink tokens left : O = " + game.getTokensOf(Color.PINK)[0]
                + " | X = " + game.getTokensOf(Color.PINK)[1]);
        tokensLeftComputer.setText("Black tokens left : O = " + game.getTokensOf(Color.BLACK)[0]
                + " | X = " + game.getTokensOf(Color.BLACK)[1]);
        freeCells.setText("Free cells left : " + game.freeCasesLeft());
        winGame.setText("The winner is " + game.getPlayer().getColor());
    }
}
