package g63737.meteo.model;

import java.time.LocalDate;

public class Model {
    private String adress;
    private LocalDate date;
    private WeatherObject datas;

    public Model(String adress, LocalDate date, WeatherObject datas) {
        this.adress = adress;
        this.date = date;
        this.datas = datas;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public WeatherObject fetch(String adress, LocalDate date){
        this.adress = adress;
        this.date = date;

        return WeatherApi.fetch(adress,date);
    }
}
