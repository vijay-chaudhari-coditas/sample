package designpatterns.observable_pattern.observer;

import designpatterns.observable_pattern.observable.IphoneObservable;

public class MobileNotification implements NotificationObserver{

    IphoneObservable iphoneObservable;

    public MobileNotification(IphoneObservable iphoneObservable) {
        this.iphoneObservable = iphoneObservable;
    }

    @Override
    public void update() {
        System.out.println("Mobile notification: Iphone is in stock, hurry up! Remaining quantity: " + iphoneObservable.getStock());
    }
}
