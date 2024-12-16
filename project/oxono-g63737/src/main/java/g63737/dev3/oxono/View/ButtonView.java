package g63737.dev3.oxono.View;

import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;

public class ButtonView extends VBox {

    private Button undoButton;
    private Button redoButton;
    private Button surrenderButton;

    public ButtonView() {
        // Créer les boutons avec des styles personnalisés
        this.undoButton = createStyledButton("Undo");
        this.redoButton = createStyledButton("Redo");
        this.surrenderButton = createStyledButton("Surrender");

        // Configurer la VBox
        this.setSpacing(15); // Espacement entre les boutons
        this.setAlignment(Pos.CENTER); // Centrer les boutons dans la VBox
        this.getChildren().addAll(undoButton, redoButton, surrenderButton);
    }

    private Button createStyledButton(String text) {
        Button button = new Button(text);

        // Appliquer les styles directement
        button.setStyle(
                "-fx-font-size: 14px; " +                // Police de taille réduite
                        "-fx-background-color: linear-gradient(to bottom, #e0e0e0, #bdbdbd); " + // Dégradé gris
                        "-fx-text-fill: black; " +              // Texte en noir
                        "-fx-border-color: #9e9e9e; " +         // Bordures gris foncé
                        "-fx-border-width: 1.5px; " +
                        "-fx-border-radius: 10px; " +           // Coins arrondis
                        "-fx-background-radius: 10px; " +
                        "-fx-padding: 5px 15px;"                // Taille compacte des boutons
        );

        // Ajouter des effets de survol
        button.setOnMouseEntered(e -> button.setStyle(
                "-fx-font-size: 14px; " +
                        "-fx-background-color: linear-gradient(to bottom, #f5f5f5, #e0e0e0); " + // Gris plus clair
                        "-fx-text-fill: black; " +
                        "-fx-border-color: #9e9e9e; " +
                        "-fx-border-width: 1.5px; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-padding: 5px 15px;"
        ));

        button.setOnMouseExited(e -> button.setStyle(
                "-fx-font-size: 14px; " +
                        "-fx-background-color: linear-gradient(to bottom, #e0e0e0, #bdbdbd); " +
                        "-fx-text-fill: black; " +
                        "-fx-border-color: #9e9e9e; " +
                        "-fx-border-width: 1.5px; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-padding: 5px 15px;"
        ));

        return button;
    }

    public void setUndoAction(EventHandler<ActionEvent> eventHandler) {
        undoButton.setOnAction(eventHandler);
    }

    public void setRedoAction(EventHandler<ActionEvent> eventHandler) {
        redoButton.setOnAction(eventHandler);
    }

    public void setSurrenderAction(EventHandler<ActionEvent> eventHandler) {
        surrenderButton.setOnAction(eventHandler);
    }
}
