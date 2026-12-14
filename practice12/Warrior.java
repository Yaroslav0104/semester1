package semester1.practice12;

public class Warrior extends RpgHero implements Poisonable{
    private boolean poisoned;
    private final int poisonDamage;

    public Warrior(String name, int hp, boolean poisoned, int poisonDamage) {
        super(name, hp);
        this.poisoned = poisoned;
        this.poisonDamage = poisonDamage;
    }

    @Override
    public boolean isPoisoned() {
        return poisoned;
    }

    @Override
    public void tickPoison() {
        if (poisoned) {
            hp -= poisonDamage;
        }
    }

    @Override
    public void takeTurnAction() {
        hp -= 15;
    }
}
