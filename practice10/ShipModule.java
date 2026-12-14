package semester1.practice10;

abstract class ShipModule {
    protected final String name;
    protected final boolean damaged;

    public ShipModule(String name, boolean damaged) {
        this.name = name;
        this.damaged = damaged;
    }
}

class ShieldGenerator extends ShipModule {
    private int shieldStrength;

    public ShieldGenerator(String name, boolean damaged, int shieldStrength) {
        super(name, damaged);
        this.shieldStrength = shieldStrength;
    }

    public void rechargeShields(int megajoules) {
        shieldStrength += megajoules;
        System.out.println(name + ": щити підзаряджено до " + shieldStrength + " МДж");
    }
}

class WarpDrive extends ShipModule {
    private final boolean containmentStable;

    public WarpDrive(String name, boolean damaged, boolean containmentStable) {
        super(name, damaged);
        this.containmentStable = containmentStable;
    }

    public boolean checkAntimatterContainment() { return containmentStable && !damaged; }
}

class LifeSupportModule extends ShipModule {
    private final double oxygenPercent;

    public LifeSupportModule(String name, boolean damaged, double oxygenPercent) {
        super(name, damaged);
        this.oxygenPercent = oxygenPercent;
    }

    public double getOxygenPercent() { return oxygenPercent; }
}
