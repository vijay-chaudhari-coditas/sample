package designpatterns.v2.behavioural.observer;

import java.util.ArrayList;
import java.util.List;

public class StockMarketImpl implements StockMarket{

    List<StockObserver> stockObservers = new ArrayList<>();
    @Override
    public void addObserver(StockObserver observer) {
        stockObservers.add(observer);
    }

    @Override
    public void removeObserver(StockObserver observer) {
        stockObservers.remove(observer);
    }

    @Override
    public void notifyObservers(String stockName, double amount) {
        for(StockObserver observer: stockObservers) {
            observer.update(stockName, amount);
        }
    }
}
