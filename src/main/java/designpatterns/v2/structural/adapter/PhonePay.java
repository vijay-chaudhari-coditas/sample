package designpatterns.v2.structural.adapter;

public class PhonePay implements PaymentGateway{
    @Override
    public void makePayment(double amount) {
        System.out.println("Paid: " + amount + " via PhonePay");
    }
}
