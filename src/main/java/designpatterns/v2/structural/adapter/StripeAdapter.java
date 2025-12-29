package designpatterns.v2.structural.adapter;

public class StripeAdapter implements PaymentGateway{
    private Stripe stripe;

    public StripeAdapter(Stripe stripe) {
        this.stripe = stripe;
    }

    @Override
    public void makePayment(double amount) {
        stripe.charge(amount);
    }
}
