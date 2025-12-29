package designpatterns.abstractfactory;

public class LuxuryVehicleFactory implements VehicleFactory{
    @Override
    public Vehicle createVehicle(String vehicleName) {
        switch (vehicleName) {
            case "octavia":
                return new SkodaOctavia();
            case "rapid":
                return new SkodaRapid();
            default:
                return null;
        }
    }
}
