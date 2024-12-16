package g63737.dev3.oxono.View;
import g63737.dev3.oxono.Model.*;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class CellView extends StackPane {
    private int row;
    private int col;
    private Shape shape;
    private Text symbol;

    public CellView(int row, int col) {
        StringBuilder style = new StringBuilder();
        style.append("-fx-background-color: rgb(136, 68, 148);");
        style.append("-fx-border-color: rgb(224, 58, 145);");
        this.setStyle(style.toString());
        this.row = row;
        this.col = col;
        setPrefSize(50, 50);
        this.shape = new Circle();
        this.symbol = new Text();
        shape.setFill(javafx.scene.paint.Color.TRANSPARENT);
        symbol = new Text();
        getChildren().addAll(shape,symbol);
    }

    // Mise à jour visuelle basée sur le contenu (Totem ou Token)
    public void update(Pawn pawn) {

        // Nettoyer le contenu précédent
        getChildren().clear();
        System.out.println("update cell");

        if (pawn instanceof Totem) {
            Totem totem = (Totem) pawn;
            Circle totemCircle = new Circle(25, javafx.scene.paint.Color.BLUE);  // Bleu pour les Totems
            shape = totemCircle;
            symbol.setText(totem.getSymbol().toString());
            //Text totemSymbol = new Text(totem.getSymbol().toString());
            symbol.setFill(javafx.scene.paint.Color.WHITE);
            symbol.setFont(Font.font(18));// Texte blanc pour contraste
            getChildren().addAll(shape, symbol);
            //System.out.println(getChildren());

        } else if (pawn instanceof Token) {
            Token token = (Token) pawn;
            Circle tokenCircle = new Circle(25, (token.getColor() == Color.PINK)
                    ? javafx.scene.paint.Color.PINK : javafx.scene.paint.Color.BLACK);
            shape = tokenCircle;
            symbol.setText(token.getSymbol().toString());//Text totemSymbol = new Text(totem.getSymbol().toString());
            symbol.setFill(javafx.scene.paint.Color.WHITE);
            symbol.setFont(Font.font(18));// Texte blanc pour contraste
            getChildren().addAll(shape, symbol);

        } else {
            shape = new Circle(25, javafx.scene.paint.Color.TRANSPARENT);
            symbol.setText("");
            getChildren().addAll(shape, symbol);
        }
        // Si la cellule est vide, on garde juste le fond.
    }

    public void highlight(boolean isValid) {
        if (isValid) {
            this.setStyle("-fx-background-color: rgb(68, 148, 68);"); // Vert pour les cellules valides
        }else{
            this.resetStyle();
        }
    }
    public void resetStyle() {
        this.setStyle("-fx-background-color: rgb(136, 68, 148);"); // Couleur de base
    }




    // Méthode pour obtenir la position
    public Position getPosition() {
        return new Position(row, col);
    }
}
