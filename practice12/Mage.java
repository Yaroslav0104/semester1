package semester1.practice12;

public class Mage extends RpgHero implements Regenerating{
    private final int healAmount;

    public Mage(String name, int hp, int healAmount) {
        super(name, hp);
        this.healAmount = healAmount;
    }

    @Override
    public void healTurn() {
        hp += healAmount;
    }

    @Override
    public void takeTurnAction() {
        hp -= 10;
    }
}
