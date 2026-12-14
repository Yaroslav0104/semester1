package semester1.practice09;

abstract class AbstractPowerPlant {
    private final String stationName;
    protected final double baseCapacityMw;

    public AbstractPowerPlant(String stationName, double baseCapacityMw) {
        this.stationName = stationName;
        this.baseCapacityMw = baseCapacityMw;
    }

    public abstract double generateMegawatts();

    public double calculateDailyProfit(double tariffPerMwh) {
        return generateMegawatts() * 24.0 * tariffPerMwh;
    }

    @Override
    public String toString() {
        return String.format("%s: поточна потужність %.2f МВт (дохід/добу: %.2f грн)",
                stationName, generateMegawatts(), calculateDailyProfit(4500.0));
    }
}
class SolarPowerPlant extends AbstractPowerPlant {
    private final double sunIntensityFactor;

    public SolarPowerPlant(String stationName, double baseCapacityMw, double sunIntensityFactor) {
        super(stationName, baseCapacityMw);
        this.sunIntensityFactor = Math.max(0.0, Math.min(1.0, sunIntensityFactor));
    }

    @Override
    public double generateMegawatts() {
        return baseCapacityMw * sunIntensityFactor;
    }
}

class WindPowerPlant extends AbstractPowerPlant {
    private final double windSpeedMs;

    public WindPowerPlant(String stationName, double baseCapacityMw, double windSpeedMs) {
        super(stationName, baseCapacityMw);
        this.windSpeedMs = windSpeedMs;
    }

    @Override
    public double generateMegawatts() {
        if (windSpeedMs < 3.0 || windSpeedMs > 25.0) return 0.0;
        return baseCapacityMw * Math.min(1.0, windSpeedMs / 15.0);
    }
}
