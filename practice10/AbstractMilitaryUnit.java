package semester1.practice10;

abstract class AbstractMilitaryUnit {
    private final String unitName;
    protected int hp;

    public AbstractMilitaryUnit(String unitName, int hp) {
        this.unitName = unitName;
        this.hp = hp;
    }

    public String getUnitName() { return unitName; }
    public abstract int getMoveSpeed();
}
interface RangedAttacker {
    int getAttackRange();
    int fireShot();
}

interface FieldHealer {
    int healAlly();
}

class HeavySniper extends AbstractMilitaryUnit implements RangedAttacker {
    private final int range;
    private final int damage;

    public HeavySniper(String name, int hp, int range, int damage) {
        super(name, hp);
        this.range = range;
        this.damage = damage;
    }

    @Override
    public int getMoveSpeed() { return 4; }
    @Override
    public int getAttackRange() { return range; }
    @Override
    public int fireShot() { return damage; }
}

class CombatMedic extends AbstractMilitaryUnit implements FieldHealer {
    private final int healPower;

    public CombatMedic(String name, int hp, int healPower) {
        super(name, hp);
        this.healPower = healPower;
    }

    @Override
    public int getMoveSpeed() { return 6; }
    @Override
    public int healAlly() { return healPower; }
}

class PaladinCaptain extends AbstractMilitaryUnit implements RangedAttacker, FieldHealer {
    private final int range;
    private final int damage;
    private final int healPower;

    public PaladinCaptain(String name, int hp, int range, int damage, int healPower) {
        super(name, hp);
        this.range = range;
        this.damage = damage;
        this.healPower = healPower;
    }

    @Override
    public int getMoveSpeed() { return 5; }
    @Override
    public int getAttackRange() { return range; }
    @Override
    public int fireShot() { return damage; }
    @Override
    public int healAlly() { return healPower; }
}

