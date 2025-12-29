package designpatterns.Observer;

public class Internet implements Observer{
    @Override
    public void update(float interest) {
        System.out.println("Internet: Interest rate is updated, new interest rate is: " + interest);
    }
}
