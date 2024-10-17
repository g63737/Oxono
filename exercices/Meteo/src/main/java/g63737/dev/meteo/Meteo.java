package g63737.dev.meteo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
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

        actionButton.setOnAction(e -> {
                actionButton(
                    textfield.getText(),
                    datePicker.getValue()
                    );
        });




        //actionButton.setOnAction(e -> actionButton(
        //textfield.getText(),
        //datePicker.getValue()));
        Scene scene = new Scene(root,500,250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    private void actionButton(String text, LocalDate value)  {
        String cityUrl = "https://nominatim.openstreetmap.org/search.php?q=" + text + "&format=jsonv2";

        try {
            // Utilisation d'HttpClient pour les requêtes HTTP
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest
                    .newBuilder()
                    .uri(URI.create(cityUrl))
                    .build();
            // Envoi de la requête et réception de la réponse
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            ObjectMapper cityObjectMapper = new ObjectMapper();
            JsonNode cityJson = cityObjectMapper
                    .readTree(response.body());
            double longitude = cityJson
                    .get(0)
                    .get("lon")
                    .asDouble();
            double latitude = cityJson
                    .get(0)
                    .get("lat")
                    .asDouble();
            System.out.println(latitude);
            System.out.println(longitude);

            String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude="+latitude+".52&longitude="+longitude+
                    ".41&current=temperature_2m&daily=weather_code,temperature_2m_max,temperature_2m_min&timezone=Europe%2FBerlin" +
                    "&start_date="+value+"&end_date="+value;


            HttpClient clientWeather = HttpClient.newHttpClient();

            HttpRequest requestWeather = HttpRequest
                    .newBuilder()
                    .uri(URI.create(weatherUrl))
                    .build();

            HttpResponse<String> responseW = clientWeather
                    .send(requestWeather, HttpResponse.BodyHandlers.ofString());
            ObjectMapper weatherObjectMapper = new ObjectMapper();
            JsonNode weatherJson = weatherObjectMapper
                    .readTree(responseW.body());

            double max = weatherJson
                    .get("daily")
                    .get("temperature_2m_max")
                    .get(0)
                    .asDouble();
            double min = weatherJson
                    .get("daily")
                    .get("temperature_2m_min")
                    .get(0)
                    .asDouble();
            int weather = weatherJson
                    .get("daily")
                    .get("weather_code")
                    .get(0)
                    .asInt();

            System.out.println(max);
            System.out.println(min);
            System.out.println(weather);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

}

