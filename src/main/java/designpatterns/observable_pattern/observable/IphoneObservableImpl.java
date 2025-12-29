package designpatterns.observable_pattern.observable;

import designpatterns.observable_pattern.observer.NotificationObserver;

import java.util.ArrayList;
import java.util.List;

public class IphoneObservableImpl implements IphoneObservable{

    List<NotificationObserver> notificationObserverList = new ArrayList<>();
    int stock = 0;

    @Override
    public void add(NotificationObserver notificationObserver) {
        notificationObserverList.add(notificationObserver);
    }

    @Override
    public void remove(NotificationObserver notificationObserver) {
        notificationObserverList.remove(notificationObserver);
    }

    @Override
    public void notifyy() {
        for(NotificationObserver notificationObserver: notificationObserverList) {
            notificationObserver.update();
        }
    }

    @Override
    public void setData(int newStock) {
        if(this.stock == 0) {
            notifyy();
        }
        this.stock += newStock;
    }

    public int getStock() {
        return stock;
    }
}
