package semester1.practice10;

abstract class AbstractCombatUnit {
    private final String name;
    protected int hp;

    public AbstractCombatUnit(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public void takeDamage(int dmg) { hp = Math.max(0, hp - dmg); }
    public void heal(int amount) { hp += amount; }
    public final boolean isAlive() { return hp > 0; }
    public abstract int calculateDamage();
}
interface CriticalStriker {
    double getCritMultiplier();
}

interface SelfRegenerating {
    int regenerateHp();
}

interface ShieldBearer {
    int absorbDamage(int incoming);
}

class BerserkerAssasin extends AbstractCombatUnit implements CriticalStriker {
    private final int baseDmg;
    private final double critMult;

    public BerserkerAssasin(String name, int hp, int baseDmg, double critMult) {
        super(name, hp);
        this.baseDmg = baseDmg;
        this.critMult = critMult;
    }

    @Override
    public int calculateDamage() { return baseDmg; }
    @Override
    public double getCritMultiplier() { return critMult; }
}

class TrollWarlord extends AbstractCombatUnit implements CriticalStriker, SelfRegenerating {
    private final int baseDmg;
    private final double critMult;
    private final int regen;

    public TrollWarlord(String name, int hp, int baseDmg, double critMult, int regen) {
        super(name, hp);
        this.baseDmg = baseDmg;
        this.critMult = critMult;
        this.regen = regen;
    }

    @Override
    public int calculateDamage() { return baseDmg; }
    @Override
    public double getCritMultiplier() { return critMult; }
    @Override
    public int regenerateHp() { return regen; }
}

class RoyalPaladin extends AbstractCombatUnit implements ShieldBearer, SelfRegenerating {
    private final int baseDmg;
    private final int armorBlock;
    private final int regen;

    public RoyalPaladin(String name, int hp, int baseDmg, int armorBlock, int regen) {
        super(name, hp);
        this.baseDmg = baseDmg;
        this.armorBlock = armorBlock;
        this.regen = regen;
    }

    @Override
    public int calculateDamage() { return baseDmg; }
    @Override
    public int absorbDamage(int incoming) { return armorBlock; }
    @Override
    public int regenerateHp() { return regen; }
}

