package g63737.meteo.model;

import java.time.LocalDate;

public class Model {
    private String adress;
    private LocalDate date;
    private WeatherObject datas;

    public Model() {
    }

    public WeatherObject fetch(String adress,LocalDate date){
        this.adress = adress;
        this.date = date;

        return WeatherApi.fetch(adress,date);
    }
}
