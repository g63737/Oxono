package g63737.meteo.view;

import javafx.scene.layout.VBox;

public class WeatherView extends VBox {
    private String name;

    private double min;

    private double max;

    private int weatherCode;

    public WeatherView(String name, String adress) {
        this.name = name;
    }

    public WeatherView(){
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMin(double min) {
        this.min = min;
    }

    public void setMax(double max) {
        this.max = max;
    }

    public void setImage(int weatherCode) {
        this.weatherCode = weatherCode;
    }
}
