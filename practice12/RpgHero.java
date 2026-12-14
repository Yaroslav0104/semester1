package semester1.practice12;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public abstract class RpgHero {
    private final String name;
    protected int hp;
    private final Set<String> activeBuffs = new HashSet<>();

    protected RpgHero(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public boolean addBuff(String buff) {
        return activeBuffs.add(buff);
    }

    public Set<String> getActiveBuffs() {
        return Collections.unmodifiableSet(activeBuffs);
    }

    public abstract void takeTurnAction();

    @Override
    public String toString() {
        return name + " (HP=" + hp + ", buffs=" + activeBuffs + ")";
    }
}
