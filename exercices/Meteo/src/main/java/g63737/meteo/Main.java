package g63737.meteo;


import g63737.meteo.controller.Controller;
import g63737.meteo.model.Model;
import g63737.meteo.view.MainView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Model model = new Model();
        MainView mainView = new MainView(stage);
        Controller controller = new Controller(model, mainView);
        mainView.setController(controller);
    }

}
