package semester1.practice09;

public class RaidParty {
    private final String guildName;
    private final AbstractHeroUnit[] members;
    private int memberCount;

    public RaidParty(String guildName, int maxMembers) {
        this.guildName = guildName;
        this.members = new AbstractHeroUnit[maxMembers];
        this.memberCount = 0;
    }

    public void addMember(AbstractHeroUnit u) {
        if (u != null && memberCount < members.length) members[memberCount++] = u;
    }

    public boolean isReadyForRaid(int dungeonDifficulty) {
        boolean hasTank = false;
        int totalPower = 0;
        for (int i = 0; i < memberCount; i++) {
            if ("Tank".equals(members[i].getRole())) hasTank = true;
            totalPower += members[i].getCombatPower();
        }
        return hasTank && totalPower > dungeonDifficulty;
    }

    @Override
    public String toString() {
        return "RaidParty['" + guildName + "', учасників=" + memberCount + "]";
    }
}
