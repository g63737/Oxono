package g63737.dev3.oxono.View;
import g63737.dev3.oxono.Model.*;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class CellView extends StackPane {
    private int row;
    private int col;
    private Rectangle background;

    public CellView(int row, int col) {
        this.row = row;
        this.col = col;
        this.background = new Rectangle(50, 50);  // Taille de la cellule
        background.setFill(javafx.scene.paint.Color.RED);  // Couleur par défaut
        background.setStroke(javafx.scene.paint.Color.DARKGRAY); // Bordure
        getChildren().add(background);
    }

    // Mise à jour visuelle basée sur le contenu (Totem ou Token)
    public void update(Pawn pawn) {

        // Nettoyer le contenu précédent
        getChildren().clear();
        getChildren().add(background);  // Garder le fond
        System.out.println("update cell");

        if (pawn instanceof Totem) {
            System.out.println("update totem");
            Totem totem = (Totem) pawn;
            System.out.println(getChildren());
            Circle totemCircle = new Circle(25, javafx.scene.paint.Color.BLUE);  // Bleu pour les Totems
            Text totemSymbol = new Text(totem.getSymbol().toString());
            totemSymbol.setFill(javafx.scene.paint.Color.WHITE);
            totemSymbol.setFont(Font.font(18));// Texte blanc pour contraste
            getChildren().addAll(totemCircle, totemSymbol);
            System.out.println(getChildren());

            background.setFill(javafx.scene.paint.Color.LIGHTYELLOW);
        } else if (pawn instanceof Token) {
            Token token = (Token) pawn;
            Circle tokenCircle = new Circle(20);

            // Déterminer la couleur du Token (Noir ou Rose)
            if (token.getColor() == Color.PINK) {
                tokenCircle.setFill(javafx.scene.paint.Color.PINK);
            } else if (token.getColor() == Color.BLACK) {
                tokenCircle.setFill(javafx.scene.paint.Color.BLACK);
            }Text tokenSymbol = new Text(token.getSymbol().toString());
            tokenSymbol.setFill(javafx.scene.paint.Color.WHITE);  // Texte blanc pour contraste
            tokenSymbol.setFont(Font.font(20));  // Taille de la police pour la forme
            getChildren().addAll(tokenCircle, tokenSymbol);

        }
        // Si la cellule est vide, on garde juste le fond.
    }

    // Méthode pour obtenir la position
    public Position getPosition() {
        return new Position(row, col);
    }
}
