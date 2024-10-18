package g63737.dev.meteo;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;


public class Meteo extends Application{

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("My first Meteo App");

        VBox root = new VBox();
        HBox input = new HBox();
        Button actionButton = new Button("GO");
        TextField textfield = new TextField();
        textfield.setPromptText("entrez une ville ");
        DatePicker datePicker = new DatePicker();
        input.setAlignment(Pos.BOTTOM_CENTER);
        textfield.setPrefColumnCount(20);
        input.setSpacing(10);
        root.getChildren().addAll(input);

        input.getChildren().addAll(textfield, datePicker, actionButton);
        input.setPadding(new Insets(10));

        VBox data = new VBox();

        Region top = new Region();
        VBox.setVgrow(top, Priority.ALWAYS);
        Region bottom = new Region();
        VBox.setVgrow(bottom, Priority.ALWAYS);

        root.getChildren().addAll(top, data, bottom, input);


        actionButton.setOnAction(e -> {
            String city = textfield.getText();
            LocalDate date = datePicker.getValue();
            if (city != null && !city.isEmpty() && date != null) {
                List<Number> weatherList = actionButton(
                        textfield.getText().toLowerCase(),
                        datePicker.getValue()
                );
                double min = (double) weatherList.get(2);
                double max = (double) weatherList.get(1);
                int weatherCode = (int) weatherList.get(0);
                //affichage sur le model
                data.getChildren().clear();
                Label minimum = new Label(String.valueOf(min));
                Label maximum = new Label(String.valueOf(max));
                Label weather = new Label(String.valueOf(weatherCode));
                data.getChildren().addAll(minimum, maximum, weather);
                data.setAlignment(Pos.CENTER);
            }
        });

        Scene scene = new Scene(root,500,250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    private List<Number> actionButton(String text, LocalDate value)  {
        List<Number> weatherList = new ArrayList<>();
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

            String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude="
                    +latitude+"&longitude="+longitude+
                    "&current=temperature_2m&daily=weather_code," +
                    "temperature_2m_max,temperature_2m_min&timezone=Europe%2FBerlin" +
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


            weatherList.add(weather);
            weatherList.add(max);
            weatherList.add(min);


        } catch (IOException | InterruptedException e) {
            e.printStackTrace();

        }return weatherList;
    }

}

