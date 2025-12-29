package designpatterns.observable_pattern;

import designpatterns.observable_pattern.observable.IphoneObservable;
import designpatterns.observable_pattern.observable.IphoneObservableImpl;
import designpatterns.observable_pattern.observer.EmailNotification;
import designpatterns.observable_pattern.observer.MobileNotification;
import designpatterns.observable_pattern.observer.NotificationObserver;

public class ObserverPattern {
    public static void main(String[] args) {
        IphoneObservable iphoneObservable = new IphoneObservableImpl();
        NotificationObserver emailNotification = new EmailNotification(iphoneObservable);
        NotificationObserver mobileNotification = new MobileNotification(iphoneObservable);

        iphoneObservable.add(emailNotification);
        iphoneObservable.add(mobileNotification);

        iphoneObservable.setData(10);

    }
}
