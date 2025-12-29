package designpatterns.v2.behavioural.strategy;

public class MeleeAttack implements AttackStrategy{
    @Override
    public void attack() {
        System.out.println("Performing a melee attack!");
    }
}
