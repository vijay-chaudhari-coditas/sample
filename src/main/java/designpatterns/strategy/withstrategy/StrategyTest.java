package designpatterns.strategy.withstrategy;

public class StrategyTest {
    public static void main(String[] args) {
       PassengerVehicle passengerVehicle = new PassengerVehicle();
        SportsVehicle sportsVehicle = new SportsVehicle(
                new SpecialDriveStrategy()
        );
        OffRoadVehicle offRoadVehicle = new OffRoadVehicle(
                new SpecialDriveStrategy()
        );

        passengerVehicle.drive();
        sportsVehicle.drive();
        offRoadVehicle.drive();
    }
}
