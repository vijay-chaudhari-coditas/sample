package designpatterns.factory.currency;

public class Rupee implements Currency{
    @Override
    public String getSymbol() {
        return "Rs";
    }
}
