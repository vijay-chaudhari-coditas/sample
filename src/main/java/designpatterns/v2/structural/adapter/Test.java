package designpatterns.v2.structural.adapter;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        PaymentGateway phonePay = new PhonePay();
        PaymentGateway bharatPe = new BharatPe();
        PaymentGateway stripe = new StripeAdapter(new Stripe());
        List<PaymentGateway> paymentGateways = new ArrayList<>();
        paymentGateways.add(phonePay);
        paymentGateways.add(bharatPe);
        paymentGateways.add(stripe);

        for(PaymentGateway pg: paymentGateways) {
            pg.makePayment(475637.52);
        }
    }
}
