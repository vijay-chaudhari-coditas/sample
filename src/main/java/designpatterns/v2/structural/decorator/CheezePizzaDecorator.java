package designpatterns.v2.structural.decorator;

public class CheezePizzaDecorator extends PizzaDecorator{
    public CheezePizzaDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Cheeze";
    }

    @Override
    public double getCost() {
        return super.getCost() + 5.0;
    }
}
