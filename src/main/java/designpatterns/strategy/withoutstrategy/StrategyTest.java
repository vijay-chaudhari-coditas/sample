package designpatterns.strategy.withoutstrategy;

public class StrategyTest {
    public static void main(String[] args) {
        PassengerVehicle passengerVehicle = new PassengerVehicle();
        SportsVehicle sportsVehicle = new SportsVehicle();
        OffRoadVehicle offRoadVehicle = new OffRoadVehicle();

        passengerVehicle.drive();
        sportsVehicle.drive();
        offRoadVehicle.drive();
    }
}
