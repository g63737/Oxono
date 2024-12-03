package Util;

public interface Observable {
    void registered(Observer o);

    void unregistered(Observer o);
}
