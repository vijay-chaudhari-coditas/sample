package designpatterns.v2.behavioural.observer;

public interface StockMarket {
    void addObserver(StockObserver observer);
    void removeObserver(StockObserver observer);
    void notifyObservers(String stockName, double price);
}
