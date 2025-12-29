package designpatterns.factory.currency;

public class USDoller implements Currency{
    @Override
    public String getSymbol() {
        return "USD";
    }
}
