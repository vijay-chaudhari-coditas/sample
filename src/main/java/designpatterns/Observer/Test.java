package designpatterns.Observer;

public class Test {
    public static void main(String[] args) {
        Loan loan = new Loan(12.45f);
        NewsPaper newsPaper = new NewsPaper();
        Internet internet = new Internet();
        loan.observerList.add(newsPaper);
        loan.observerList.add(internet);
        loan.notifyObservers();
    }
}
