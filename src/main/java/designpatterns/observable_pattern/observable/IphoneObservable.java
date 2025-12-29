package designpatterns.observable_pattern.observable;

import designpatterns.observable_pattern.observer.NotificationObserver;

public interface IphoneObservable {
    void add(NotificationObserver notificationObserver);
    void remove(NotificationObserver notificationObserver);
    void notifyy();
    void setData(int stock);
    int getStock();
}
