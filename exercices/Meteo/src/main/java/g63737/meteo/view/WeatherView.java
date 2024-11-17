package g63737.meteo.view;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class WeatherView extends VBox {
    private String name;
    private double tempMin;
    private double tempMax;
    private int weatherCode;

    private Text nameText;
    private Text tempMinText;
    private Text tempMaxText;
    private ImageView imageView;

    public WeatherView() {
        this.nameText = new Text();
        this.tempMinText = new Text();
        this.tempMaxText = new Text();
        this.imageView = new ImageView();

        this.getChildren().addAll(this.nameText, this.tempMinText, this.tempMaxText, this.imageView);
    }

    public WeatherView(String name, double tempMin, double tempMax, int weatherCode) {
        this.name = name;
        this.tempMin = tempMin;
        this.tempMax = tempMax;
        this.weatherCode = weatherCode;
    }

    public void setName(String name) {
        this.name = name;
        this.nameText.setText("Ville : " + this.name);
    }

    public void setTempMin(double tempMin) {
        this.tempMin = tempMin;
        this.tempMinText.setText("Min : " + this.tempMin);
    }

    public void setTempMax(double tempMax) {
        this.tempMax = tempMax;
        this.tempMaxText.setText("Max : " + this.tempMax);
    }

    public void setWeatherCode(int weatherCode) {
        this.weatherCode = weatherCode;
        Images images = new Images();
        Image image = images.getImage(weatherCode).getImage();
        this.imageView.setImage(image);
        this.imageView.setFitHeight(200);
        this.imageView.setFitWidth(200);
        //this.imageView.setImage(images.getImage(this.weatherCode));
    }
}