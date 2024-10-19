package g63737.meteo.controller;

import g63737.meteo.model.Model;
import g63737.meteo.view.MainView;

import java.time.LocalDate;

public class Controller {

    private Model model;
    private MainView view;

    public Controller(Model model, MainView view) {
        this.model = model;
        this.view = view;
    }

    public void actionFetch(String adress, LocalDate date){

    }
}
