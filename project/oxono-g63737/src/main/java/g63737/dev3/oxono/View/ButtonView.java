package g63737.dev3.oxono.View;

import javafx.scene.control.Button;
import g63737.dev3.oxono.Model.Game;
import javafx.scene.layout.VBox;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;

public class ButtonView extends VBox {

    private Button undoButton;
    private Button redoButton;
    private Button surrenderButton;

    public ButtonView( Button undoButton, Button redoButton, Button surrenderButton) {
        this.undoButton = undoButton;
        this.redoButton = redoButton;
        this.surrenderButton = surrenderButton;

        // Ajouter les boutons à la VBox
        this.setSpacing(10); // Espacement entre les boutons
        this.getChildren().addAll(undoButton, redoButton, surrenderButton);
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