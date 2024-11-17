package g63737.meteo.model;

import g63737.meteo.util.Observable;
import g63737.meteo.util.Observer;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Model implements Observable {

    private List<Observer> observerList = new ArrayList<>();

    private String adress;
    private LocalDate date;
    private WeatherObject datas;

    /*public Model(String adress, LocalDate date, WeatherObject datas) {
        this.adress = adress;
        this.date = date;
        this.datas = datas;
    }*/

    public Model() {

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

    public void notifyObservers() {
        for(Observer o : this.observerList){
            o.update(this.datas);
        }
    }

    @Override
    public void registered(Observer o) {
        if(!observerList.contains(o)){
            observerList.add(o);
        }

    }

    @Override
    public void unregistered(Observer o) {
        if(observerList.contains(o)){
            observerList.remove(o);
        }

    }

}
