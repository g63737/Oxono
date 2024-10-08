

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;


import static javafx.application.Application.launch;

public class HelloWorld
        extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("My First JavaFX App");

        BorderPane root = new BorderPane();
        Text helloText = new Text("Hello World");
        root.setCenter(helloText);
        Scene scene = new Scene(root, 300, 150);
        primaryStage.setScene(scene);
        //primaryStage.initStyle(StageStyle.TRANSPARENT);
        primaryStage.show();
        helloText.setText("Hello Fabiola");
        helloText.setFont(Font.font("New Times Roman",20));
        helloText.setFill(Color.RED);


    }

    @Override
    public void init(){
        System.out.println("lancement hello world");
    }

    @Override
    public void stop(){
        System.out.println("fin de la session");
    }
}


