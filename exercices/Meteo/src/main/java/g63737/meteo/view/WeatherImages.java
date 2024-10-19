package g63737.meteo.view;

import javafx.scene.image.Image;

import java.util.List;
import java.util.ArrayList;

public enum WeatherImages {
    CLEAR_SKY("file:src/images/clear_sky.png"),
    DRIZZLE("file:src/images/drizzle.png"),
    FOG("file:src/images/fog.png"),
    FREEZING_DRIZZLE("file:src/images/freezing_drizzle.png"),
    FREEZING_RAIN("file:src/images/freezing_rain.png"),
    HEAVY_RAIN("file:src/images/heavy_rain.png"),
    HEAVY_THUNDER_RAIN("file:src/images/heavy_thunder_rain.png"),
    PARTLY_CLOUDY("file:src/images/partly_cloudy.png"),
    RAIN_SHOWER("file:src/images/rain_shower.png"),
    SNOW("file:src/images/snow.png"),
    SNOW_GRAINS("file:src/images/snow_grains.png"),
    SNOW_STORM("file:src/images/snow_storm.png"),
    THUNDER("file:src/images/thunder.png");

    private final Image image;

    // Constructeur enum
    WeatherImages(String imagePath) {
        this.image = new Image(imagePath, 0, 100, false, false);
    }

    public Image getImage() {
        return image;
    }

    // Méthode pour obtenir l'image en fonction du code météo

    }

