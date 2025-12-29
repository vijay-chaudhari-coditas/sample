package designpatterns.decorator;

public class Decorator {
    public static void main(String[] args) {
        ExtraCheese pizza = new ExtraCheese(new VegDelight());
        Mashroom mashroomPizza = new Mashroom(pizza);
        System.out.println(mashroomPizza.cost());
    }
}
