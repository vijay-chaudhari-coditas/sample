package designpatterns.strategy.withoutstrategy;

public class SportsVehicle extends Vehicle{

    @Override
    public void drive() {
        System.out.println("Special drive strategy");
    }
}
