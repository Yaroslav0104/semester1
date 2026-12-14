package semester1.practice09;

abstract class AbstractHeroUnit {
    private final String name;
    protected final int hp;

    public AbstractHeroUnit(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public abstract int getCombatPower();
    public abstract String getRole();
}

class TankWarrior extends AbstractHeroUnit {
    private final int armor;

    public TankWarrior(String name, int hp, int armor) {
        super(name, hp);
        this.armor = armor;
    }

    @Override
    public int getCombatPower() { return (hp / 10) + armor * 3; }
    @Override
    public String getRole() { return "Tank"; }
}

class ArcaneMage extends AbstractHeroUnit {
    private final int intellect;
    private final int spellPower;

    public ArcaneMage(String name, int hp, int intellect, int spellPower) {
        super(name, hp);
        this.intellect = intellect;
        this.spellPower = spellPower;
    }

    @Override
    public int getCombatPower() { return intellect * 2 + spellPower; }
    @Override
    public String getRole() { return "Mage"; }
}
