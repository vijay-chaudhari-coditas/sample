package designpatterns.v2.behavioural.strategy;

public class RageAttack implements AttackStrategy{
    @Override
    public void attack() {
        System.out.println("Performing a rage attack!");
    }
}
