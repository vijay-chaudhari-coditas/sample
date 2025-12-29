package designpatterns.v2.behavioural.strategy;

public class Character {
    private AttackStrategy attackStrategy;
    public void setAttackStrategy(AttackStrategy attackStrategy) {
        this.attackStrategy = attackStrategy;
    }

    public void attack() {
        attackStrategy.attack();
    }
}
