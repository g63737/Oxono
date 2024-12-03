package g63737.meteo.view;

import g63737.meteo.model.WeatherObject;
import g63737.meteo.util.Observer;

public class ConsolWeatherView implements Observer {
    @Override
    public void update(Object param) {
        WeatherObject weatherObject = (WeatherObject) param;
        System.out.println("-".repeat(50));
        System.out.println(weatherObject.tempMax()
                + " " + weatherObject.tempMin()
                + " " + weatherObject.locality());
        System.out.println("-".repeat(50));
    }
}
