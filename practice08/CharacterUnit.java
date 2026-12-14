package semester1.practice08;

public class CharacterUnit {
    private String name;
    protected int hp;
    protected int maxHp;
    protected int armor;

    public CharacterUnit(String name, int maxHp, int armor) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.armor = armor;
    }

    public void takeDamage(int rawDamage) {
        int actual = Math.max(1, rawDamage - armor);
        hp = Math.max(0, hp - actual);
    }

    @Override
    public String toString() {
        int filled = (int) Math.round(((double) hp / maxHp) * 10);
        String bar = "█".repeat(Math.max(0, filled)) + "░".repeat(Math.max(0, 10 - filled));
        return String.format("%s [%s] %d/%d HP", name, bar, hp, maxHp);
    }
}

class ShieldedPaladin extends CharacterUnit {
    private int shieldPoints;

    public ShieldedPaladin(String name, int maxHp, int armor, int shieldPoints) {
        super(name, maxHp, armor);
        this.shieldPoints = shieldPoints;
    }

    @Override
    public void takeDamage(int rawDamage) {
        if (shieldPoints >= rawDamage) {
            shieldPoints -= rawDamage;
        } else {
            int remaining = rawDamage - shieldPoints;
            shieldPoints = 0;
            super.takeDamage(remaining);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " | Щит: " + shieldPoints;
    }
}
