package designpatterns.v2.behavioural.strategy;

public class Test {
    public static void main(String[] args) {
        Character character = new Character();
        character.setAttackStrategy(new MeleeAttack());
        character.attack();

        character.setAttackStrategy(new SpellAttack());
        character.attack();;

        character.setAttackStrategy(new RageAttack());
        character.attack();
    }
}
