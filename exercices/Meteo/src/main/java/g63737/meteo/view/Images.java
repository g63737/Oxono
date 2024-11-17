package g63737.meteo.view;

import javafx.scene.image.ImageView;

import java.util.ArrayList;
import java.util.List;

import static g63737.meteo.view.WeatherImages.*;

public class Images {
    public ImageView getImage(int weatherCode) {
        List<WeatherImages> listView = new ArrayList<>();
        listView.add(CLEAR_SKY);    // 0
        listView.add(DRIZZLE);      // 1,2,3
        listView.add(FOG);          // 45,48
        listView.add(FREEZING_DRIZZLE);  // 56,57
        listView.add(FREEZING_RAIN); // 66,67
        listView.add(HEAVY_RAIN);    // 61,63,65
        listView.add(HEAVY_THUNDER_RAIN); // 96,99
        listView.add(PARTLY_CLOUDY); // 1,2,3
        listView.add(RAIN_SHOWER);   // 80,81,82
        listView.add(SNOW);          // 71,73,75
        listView.add(SNOW_GRAINS);   // 77
        listView.add(SNOW_STORM);    // 85,86
        listView.add(THUNDER);       // 95

        javafx.scene.image.Image img = switch (weatherCode) {
            case 0 -> CLEAR_SKY.getImage();
            case 1, 2, 3 -> PARTLY_CLOUDY.getImage();
            case 45, 48 -> FOG.getImage();
            case 51, 53,52, 55 -> DRIZZLE.getImage();
            case 56, 57 -> FREEZING_DRIZZLE.getImage();
            case 61, 63, 65 -> HEAVY_RAIN.getImage();
            case 66, 67 -> FREEZING_RAIN.getImage();
            case 71, 73, 75 -> SNOW.getImage();
            case 77 -> SNOW_GRAINS.getImage();
            case 80, 81, 82 -> RAIN_SHOWER.getImage();
            case 85, 86 -> SNOW_STORM.getImage();
            case 95 -> THUNDER.getImage();
            case 96, 99 -> HEAVY_THUNDER_RAIN.getImage();
            default -> throw new IllegalStateException("Unexpected weather code: " + weatherCode);
        };

        return new ImageView(img);
    }
}
