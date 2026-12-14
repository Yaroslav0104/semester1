package semester1.practice12;

public class Ranger extends RpgHero implements Poisonable, Regenerating{
    private boolean poisoned;
    private final int poisonDamage;
    private final int healAmount;

    public Ranger(String name, int hp, boolean poisoned, int poisonDamage, int healAmount) {
        super(name, hp);
        this.poisoned = poisoned;
        this.poisonDamage = poisonDamage;
        this.healAmount = healAmount;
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
    public void healTurn() {
        hp += healAmount;
    }

    @Override
    public void takeTurnAction() {
        hp -= 12;
    }
}
