package g63737.meteo.controller;

import g63737.meteo.model.Model;
import g63737.meteo.model.WeatherObject;
import g63737.meteo.view.ConsolWeatherView;
import g63737.meteo.view.MainView;

import java.time.LocalDate;

public class Controller {

    private Model model;
    private MainView view;
    private ConsolWeatherView consolWeatherView;

    public Controller(Model model, MainView view, ConsolWeatherView consolWeatherView) {
        this.model = model;
        this.view = view;
        this.consolWeatherView = consolWeatherView;
        this.model.registered(view);
        this.model.registered(consolWeatherView);
    }

    public void actionFetch(String adress, LocalDate date){
        try {
            this.model.setInput(adress, date);
        } catch (Exception e) {
            System.out.println("Erreur en collectant les données");
        }
        //WeatherObject weatherData = model.fetch(adress, date);
        //view.update(weatherData);
    }
}
