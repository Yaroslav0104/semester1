package semester1.practice09;

public class WeaponItem {
    private final String name;
    private final int bonusDamage;
    private int durability;

    public WeaponItem(String name, int bonusDamage, int durability) {
        this.name = name;
        this.bonusDamage = Math.max(0, bonusDamage);
        this.durability = Math.max(0, Math.min(100, durability));
    }

    public int useWeapon() {
        if (durability <= 0) return 0;
        durability = Math.max(0, durability - 10);
        return bonusDamage;
    }

    @Override
    public String toString() {
        return name + " (+" + bonusDamage + " ATK, міцність: " + durability + "%)";
    }
}

class HeroCharacter {
    private final String nickname;
    private final int baseStrength;
    private WeaponItem equippedWeapon;

    public HeroCharacter(String nickname, int baseStrength) {
        this.nickname = nickname;
        this.baseStrength = Math.max(1, baseStrength);
    }

    public void equip(WeaponItem newWeapon) { this.equippedWeapon = newWeapon; }
    public void unequip() { this.equippedWeapon = null; }

    public int attack() {
        int bonus = (equippedWeapon != null) ? equippedWeapon.useWeapon() : 0;
        return baseStrength + bonus;
    }

    @Override
    public String toString() {
        return "Hero{nick='" + nickname + "', str=" + baseStrength + ", weapon=" + equippedWeapon + "}";
    }
}
