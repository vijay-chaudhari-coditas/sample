package designpatterns.v2.structural.adapter;

public class Stripe {
    public void charge(double amount) {
        System.out.println("Paid: " + amount + " via Stripe");
    }
}
