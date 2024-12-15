package g63737.dev3.oxono.View;

import g63737.dev3.oxono.Model.Color;
import g63737.dev3.oxono.Model.Game;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class ContextView extends VBox {
    private Label whichPlayer;
    private Label tokensLeftHuman;
    private Label tokensLeftComputer;
    private Label freeCells;

    public ContextView() {
        whichPlayer = new Label();
        tokensLeftHuman = new Label();
        tokensLeftComputer = new Label();
        freeCells = new Label();
        getChildren().addAll(whichPlayer, tokensLeftHuman, tokensLeftComputer, freeCells);
    }

    void updateView(Game game) {
        whichPlayer.setText("Turn of the player : " + game.getPlayer());
        tokensLeftHuman.setText("Pink tokens left : " + " O = " + game.getTokensOf(Color.PINK)[0]
                + " | X = " + game.getTokensOf(Color.PINK)[1]);
        tokensLeftComputer.setText("Black tokens left : " + " O = " + game.getTokensOf(Color.BLACK)[0]
                + " | X = " + game.getTokensOf(Color.BLACK)[1]);
        freeCells.setText("Free cells left : " + game.freeCasesLeft());
    }
}