package designpatterns.Observer;

import java.util.ArrayList;
import java.util.List;

public class Loan implements Subject{

    List<Observer> observerList = new ArrayList<>();
    private float interest;

    public Loan(float v) {
        interest = v;
    }

    @Override
    public void registerObserver(Observer observer) {
        observerList.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for(Observer observer: observerList) {
            System.out.println("Notifying observers on change in interest rates");
            observer.update(interest);
        }
    }
}
