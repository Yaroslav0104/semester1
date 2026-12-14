package semester1.practice09;

public class ServerNode {
    private final String ipAddress;
    private final int totalRamGb;
    private int usedRamGb;
    private final boolean online;

    public ServerNode(String ipAddress, int totalRamGb, int usedRamGb, boolean online) {
        this.ipAddress = ipAddress;
        this.totalRamGb = totalRamGb;
        this.usedRamGb = usedRamGb;
        this.online = online;
    }

    public int getFreeRamGb() { return totalRamGb - usedRamGb; }
    public boolean isOnline() { return online; }
    public void allocateRam(int ram) { this.usedRamGb += ram; }

    @Override
    public String toString() {
        return ipAddress + " (RAM: " + usedRamGb + "/" + totalRamGb + "GB, online=" + online + ")";
    }
}
