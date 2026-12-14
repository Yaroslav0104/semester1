package semester1.practice09;

abstract class AbstractSensor {
    private final String location;
    private final double minSafe;
    private final double maxSafe;

    public AbstractSensor(String location, double minSafe, double maxSafe) {
        this.location = location;
        this.minSafe = minSafe;
        this.maxSafe = maxSafe;
    }

    public abstract double readValue();
    public abstract String getUnit();

    public final boolean isAlarmTriggered() {
        double val = readValue();
        return val < minSafe || val > maxSafe;
    }

    @Override
    public String toString() {
        return String.format("Sensor[%s]: %.2f %s (Alarm=%b)",
                location, readValue(), getUnit(), isAlarmTriggered());
    }
}
class PressureSensor extends AbstractSensor {
    private final double rawBar;
    private final double multiplier;

    public PressureSensor(String location, double minSafe, double maxSafe, double rawBar, double multiplier) {
        super(location, minSafe, maxSafe);
        this.rawBar = rawBar;
        this.multiplier = multiplier;
    }

    @Override
    public double readValue() { return rawBar * multiplier; }

    @Override
    public String getUnit() { return "бар"; }
}

class RadiationSensor extends AbstractSensor {
    private final double microSieverts;

    public RadiationSensor(String location, double minSafe, double maxSafe, double microSieverts) {
        super(location, minSafe, maxSafe);
        this.microSieverts = microSieverts;
    }

    @Override
    public double readValue() { return microSieverts; }

    @Override
    public String getUnit() { return "мкЗв/год"; }
}
