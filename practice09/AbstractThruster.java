package semester1.practice09;

abstract class AbstractThruster {
    private final String thrusterId;

    public AbstractThruster(String thrusterId) { this.thrusterId = thrusterId; }
    public abstract double getThrustKn();
    public abstract double getFuelBurnRate();
}

class ChemicalThruster extends AbstractThruster {
    private final double thrustKn;
    private final double burnRate;

    public ChemicalThruster(String id, double thrustKn, double burnRate) {
        super(id);
        this.thrustKn = thrustKn;
        this.burnRate = burnRate;
    }

    @Override
    public double getThrustKn() { return thrustKn; }
    @Override
    public double getFuelBurnRate() { return burnRate; }
}

class IonThruster extends AbstractThruster {
    private final double thrustKn;
    private final double burnRate;

    public IonThruster(String id, double thrustKn, double burnRate) {
        super(id);
        this.thrustKn = thrustKn;
        this.burnRate = burnRate;
    }

    @Override
    public double getThrustKn() { return thrustKn; }
    @Override
    public double getFuelBurnRate() { return burnRate; }
}

