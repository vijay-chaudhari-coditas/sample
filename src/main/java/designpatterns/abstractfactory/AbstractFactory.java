package designpatterns.abstractfactory;

public class AbstractFactory {
    public static void main(String[] args) {
        VehicleFactory luxuryVehicleFactory = new LuxuryVehicleFactory();
        VehicleFactory ordinaryVehicleFactory = new OrdinaryVehicleFactory();
        Vehicle octavia = luxuryVehicleFactory.createVehicle("octavia");
        octavia.average();

        Vehicle swift = ordinaryVehicleFactory.createVehicle("swift");
        swift.average();

        Vehicle harrier = ordinaryVehicleFactory.createVehicle("harrier");
        harrier.average();
    }
}
