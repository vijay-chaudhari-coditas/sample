package designpatterns.factory.currency;

public class CurrencyFactory {

    public static Currency getCurrency(String country) {
        if(country.equalsIgnoreCase("India")) {
            return new Rupee();
        } else if(country.equalsIgnoreCase("America")) {
            return new USDoller();
        }
        throw new IllegalArgumentException("No such currency");
    }

    public static void main(String[] args) {
        Currency rupee = CurrencyFactory.getCurrency("India");
        Currency usd = CurrencyFactory.getCurrency("America");

        System.out.println(rupee.getSymbol());
        System.out.println(usd.getSymbol());

    }

}

