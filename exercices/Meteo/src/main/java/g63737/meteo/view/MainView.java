package g63737.meteo.view;

import g63737.meteo.controller.Controller;
import g63737.meteo.model.WeatherObject;
import g63737.meteo.util.Observer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;

public class MainView implements Observer {
    private Controller controller;
    private WeatherView weatherView;
    private InputView inputView;


    public MainView(Stage primaryStage) {
        primaryStage.setTitle("Météo App");

        // Crée les éléments de l'interface utilisateur
        VBox root = new VBox();
        root.setPadding(new Insets(10));
        root.setSpacing(10);

        // Conteneur pour les entrées utilisateur (ville + date)
        HBox input = new HBox();
        input.setAlignment(Pos.BOTTOM_CENTER);
        input.setSpacing(10);

        TextField cityField = new TextField();
        cityField.setPromptText("Entrez une ville");

        DatePicker datePicker = new DatePicker();
        Button actionButton = new Button("GO");

        input.getChildren().addAll(cityField, datePicker, actionButton);

        // Conteneur pour afficher la vue météo
        weatherView = new WeatherView();

        // Espaces pour équilibrer l'interface
        Region topSpacer = new Region();
        VBox.setVgrow(topSpacer, Priority.ALWAYS);

        Region bottomSpacer = new Region();
        VBox.setVgrow(bottomSpacer, Priority.ALWAYS);

        // Ajout des éléments au conteneur principal
        root.getChildren().addAll(topSpacer, weatherView, bottomSpacer, input);

        // Crée la scène principale
        Scene scene = new Scene(root, 400, 500);
        primaryStage.setScene(scene);
        primaryStage.show();

        // Configure le bouton d'action pour déclencher le contrôle de la météo
        actionButton.setOnAction(e -> {
            String city = cityField.getText();
            LocalDate date = datePicker.getValue();
            if (city != null && !city.isEmpty() && date != null) {
                // Utilise le contrôleur pour récupérer les données météo
                controller.actionFetch(city.toLowerCase(), date);
            }
        });
    }

    // Injecte le contrôleur pour gérer la logique métier
    public void setController(Controller controller) {
        this.controller = controller;
    }

    // Met à jour la vue avec les données météo (ancienne méthode avant l'observeur'
    /*public void updateWeatherView(String locality, double tempMin, double tempMax, int weatherCode) {
        weatherView.setName(locality);
        weatherView.setTempMin(tempMin);
        weatherView.setTempMax(tempMax);
        weatherView.setWeatherCode(weatherCode);
    }*/

    @Override
    public void update(Object param) {
        WeatherObject weatherObject = (WeatherObject)param;
        weatherView.setName(weatherObject.locality());
        weatherView.setTempMin(weatherObject.tempMin());
        weatherView.setTempMax(weatherObject.tempMax());
        weatherView.setWeatherCode(weatherObject.weatherCode());




    }
}
