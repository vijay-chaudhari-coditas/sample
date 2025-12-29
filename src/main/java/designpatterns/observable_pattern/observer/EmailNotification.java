package designpatterns.observable_pattern.observer;

import designpatterns.observable_pattern.observable.IphoneObservable;

public class EmailNotification implements NotificationObserver{

    IphoneObservable iphoneObservable;

    public EmailNotification(IphoneObservable iphoneObservable) {
        this.iphoneObservable = iphoneObservable;
    }

    @Override
    public void update() {
        System.out.println("Email notification: Iphone is in stock, hurry up! Remaining quantity: " + iphoneObservable.getStock());
    }
}
