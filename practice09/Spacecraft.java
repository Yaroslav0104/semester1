package semester1.practice09;

public class Spacecraft {
    private final String shipName;
    private final double dryMassTons;
    private final AbstractThruster[] thrusters;
    private int count;

    public Spacecraft(String shipName, double dryMassTons, int maxThrusters) {
        this.shipName = shipName;
        this.dryMassTons = dryMassTons;
        this.thrusters = new AbstractThruster[maxThrusters];
        this.count = 0;
    }

    public void addThruster(AbstractThruster t) {
        if (t != null && count < thrusters.length) thrusters[count++] = t;
    }

    public double getTotalThrustKn() {
        double sum = 0;
        for (int i = 0; i < count; i++) sum += thrusters[i].getThrustKn();
        return sum;
    }

    public double getInitialAcceleration() {
        return getTotalThrustKn() / dryMassTons;
    }

    @Override
    public String toString() {
        return String.format("Spacecraft['%s', totalThrust=%.2f kN, accel=%.2f м/с²]",
                shipName, getTotalThrustKn(), getInitialAcceleration());
    }
}
