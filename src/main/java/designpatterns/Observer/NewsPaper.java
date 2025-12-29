package designpatterns.Observer;

public class NewsPaper implements Observer{
    @Override
    public void update(float interest) {
        System.out.println("NewsPaper: Interest rate is updated, new interest rate is: " + interest);
    }
}
