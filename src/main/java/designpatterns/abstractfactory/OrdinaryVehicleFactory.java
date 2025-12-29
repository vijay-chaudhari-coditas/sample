package designpatterns.abstractfactory;

public class OrdinaryVehicleFactory implements VehicleFactory{
    @Override
    public Vehicle createVehicle(String vehicleName) {
        switch(vehicleName) {
            case "swift":
                return new MarutiSwift();
            case "harrier":
                return new TataHarrier();
            default:
                return null;
        }
    }
}
