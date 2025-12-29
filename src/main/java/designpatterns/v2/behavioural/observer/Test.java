package designpatterns.v2.behavioural.observer;

public class Test {
    public static void main(String[] args) {
        StockMarket stockMarket = new StockMarketImpl();

        StockObserver investor1 = new Investor("Vijay");
        StockObserver investor2 = new Investor("Tejas");

        stockMarket.addObserver(investor1);
        stockMarket.addObserver(investor2);

        stockMarket.notifyObservers("INFY", 1500.5);
        stockMarket.removeObserver(investor2);
        stockMarket.notifyObservers("TCS", 3976);
    }
}
