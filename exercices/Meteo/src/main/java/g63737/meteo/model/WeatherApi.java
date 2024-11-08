package g63737.meteo.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class WeatherApi {


    static WeatherObject fetch(String adress, LocalDate date) {

        String cityUrl = "https://nominatim.openstreetmap.org/search.php?q=" + adress + "&format=jsonv2";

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
                    + latitude + "&longitude=" + longitude +
                    "&current=temperature_2m&daily=weather_code," +
                    "temperature_2m_max,temperature_2m_min&timezone=Europe%2FBerlin" +
                    "&start_date=" + date + "&end_date=" + date;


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

            return new WeatherObject(adress, date, weather,min,max);

        } catch (WeatherException e ) {
            throw new RuntimeException(e);
        } catch (JsonMappingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
