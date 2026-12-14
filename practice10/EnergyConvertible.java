package semester1.practice10;

interface EnergyConvertible {
    double SPEED_OF_LIGHT = 299_792_458.0;
    double JOULES_PER_KWH = 3_600_000.0;

    double getEnergyJoules();

    default double getEnergyKwh() {
        return getEnergyJoules() / JOULES_PER_KWH;
    }
}
class KineticBody implements EnergyConvertible {
    private final double massKg;
    private final double velocityMs;

    public KineticBody(double massKg, double velocityMs) {
        this.massKg = massKg;
        this.velocityMs = velocityMs;
    }

    @Override
    public double getEnergyJoules() { return 0.5 * massKg * velocityMs * velocityMs; }
}

class BatteryCell implements EnergyConvertible {
    private final double capacityWh;

    public BatteryCell(double capacityWh) { this.capacityWh = capacityWh; }

    @Override
    public double getEnergyJoules() { return capacityWh * 3600.0; }
}
