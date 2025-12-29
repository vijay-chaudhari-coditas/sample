package designpatterns.v2.structural.decorator;

public class Test {
    public static void main(String[] args) {
        Pizza pizza = new PepperoniDecorator(new CheezePizzaDecorator(new BasicPizza()));
        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());
    }
}
