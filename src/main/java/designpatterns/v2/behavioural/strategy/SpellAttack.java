package designpatterns.v2.behavioural.strategy;

public class SpellAttack implements AttackStrategy{
    @Override
    public void attack() {
        System.out.println("Casting a spell!");
    }
}
