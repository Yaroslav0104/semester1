package semester1.practice10;

interface Dimmable {
    void setBrightness(int percent);
}
interface HeatingCapable {
    void setTargetTemperature(double celsius);
}

class SmartLedChandelier extends AbstractSmartAppliance implements Dimmable {
    private final double maxWatts;
    private int brightness = 100;

    public SmartLedChandelier(String room, String model, double maxWatts) {
        super(room, model);
        this.maxWatts = maxWatts;
    }

    @Override
    public void setBrightness(int percent) { this.brightness = Math.max(0, Math.min(100, percent)); }
    @Override
    public double getCurrentWatts() { return poweredOn ? maxWatts * (brightness / 100.0) : 0.0; }
}

class SmartUnderfloorHeating extends AbstractSmartAppliance implements HeatingCapable {
    private final double nominalWatts;
    private double targetTemp = 22.0;

    public SmartUnderfloorHeating(String room, String model, double nominalWatts) {
        super(room, model);
        this.nominalWatts = nominalWatts;
    }

    @Override
    public void setTargetTemperature(double celsius) { this.targetTemp = celsius; }
    @Override
    public double getCurrentWatts() { return poweredOn && targetTemp > 20.0 ? nominalWatts : 0.0; }
}
