package g63737.meteo.util;

public interface Observable {
    void registered(Observer o);

    void unregistered(Observer o);
}
