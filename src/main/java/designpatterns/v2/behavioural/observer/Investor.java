package designpatterns.v2.behavioural.observer;

public class Investor implements StockObserver{

    String name;

    public Investor(String name) {
        this.name = name;
    }

    @Override
    public void update(String stockName, double price) {
        System.out.println("Hi, "+name+", the price for " + stockName + " is updated to " + price);
    }
}
