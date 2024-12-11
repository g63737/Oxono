package g63737.dev3.oxono.Util;

public interface Observable {
    void registered(Observer o);

    void unregistered(Observer o);
}
