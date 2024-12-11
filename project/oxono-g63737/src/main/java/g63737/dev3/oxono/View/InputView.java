package g63737.dev3.oxono.View;

import javafx.scene.layout.HBox;
import javafx.scene.control.TextField;
import g63737.dev3.oxono.Model.Game;

public class InputView extends HBox {
    private Game game;
    private TextField input;

    public InputView(Game game) {
        this.game = game;
        this.input = new TextField();
        this.getChildren().add(input);
    }

}
