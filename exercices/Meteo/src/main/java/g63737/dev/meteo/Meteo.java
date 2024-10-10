package g63737.dev.meteo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.net.http.HttpClient;


public class Meteo extends Application{

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("My first Meteo App");

        HBox root = new HBox();
        Button actionButton = new Button("GO");
        TextField textfield = new TextField();
        textfield.setPromptText("entrez une ville ");
        DatePicker datePicker = new DatePicker();
        root.setAlignment(Pos.BASELINE_CENTER);
        root.setAlignment(Pos.BOTTOM_CENTER);
        textfield.setPrefColumnCount(20);
        root.setSpacing(10);
        root.setPadding(new Insets(10));

        root.getChildren().addAll(textfield, datePicker, actionButton);

        HttpClient client = new HttpClient();
        Request request = new Request.Builder()
                .url("https://api.open-meteo.com/v1/forecast?latitude=52.52&longitude=13.41&current=temperature_2m&daily=weather_code,temperature_2m_max,temperature_2m_min&timezone=Europe%2FBerlin&start_date=2024-09-30&end_date=2024-09-30")
                .get()
                .build();

        Response response = client.newCall(request).execute();








        //actionButton.setOnAction(e -> actionButton(
        //textfield.getText(),
        //datePicker.getValue()));
        Scene scene = new Scene(root,500,250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
