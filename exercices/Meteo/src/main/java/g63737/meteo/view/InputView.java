package g63737.meteo.view;

import javafx.scene.layout.HBox;

import java.awt.*;
import java.time.LocalDate;

public class InputView extends HBox {
    private TextField text;
    private LocalDate date;

    public InputView(TextField text, LocalDate date) {
        this.text = text;
        this.date = date;
    }

    public void InputView(){

    }

    public TextField getText() {
        return text;
    }

    public LocalDate getDate() {
        return date;
    }


}
