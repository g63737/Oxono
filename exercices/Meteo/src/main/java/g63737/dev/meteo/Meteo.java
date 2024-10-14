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
import okhttp3.Request;
import okhttp3.Response;
import  java.net.http.HttpClient;
import java.time.LocalDate;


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

        actionButton.setOnAction(e -> actionButton(
            textfield.getText(),
            datePicker.getValue()
            ));




        //actionButton.setOnAction(e -> actionButton(
        //textfield.getText(),
        //datePicker.getValue()));
        Scene scene = new Scene(root,500,250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void actionButton(String text, LocalDate value) {
        String url = "https://nominatim.openstreetmap.org/search.php?q=" + city + "&format=jsonv2";
        HttpClient client = HttpClient.newHttpClient();
        Request request = new Request.Builder().url(url).get().build()
                .url("https://nominatim.openstreetmap.org/search.php?q="+textfield+"&format=jsonv2")
                .get()
                .build();

        Response response = client.newCall(request).execute();
    }
}
