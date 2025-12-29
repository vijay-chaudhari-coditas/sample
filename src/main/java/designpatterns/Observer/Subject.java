package designpatterns.Observer;

public interface Subject {
    public void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
}
