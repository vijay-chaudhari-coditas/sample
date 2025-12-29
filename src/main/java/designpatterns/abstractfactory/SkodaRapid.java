package designpatterns.abstractfactory;

public class SkodaRapid implements Vehicle{
    @Override
    public void average() {
        System.out.println("SkodaRapid average: " + 15);
    }
}
