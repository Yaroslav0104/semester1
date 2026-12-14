package semester1.practice09;

public class ClimateController {
    private final TemperatureSensor sensor;
    private final HeatingUnit heater;
    private final double targetTemp;

    public ClimateController(double initialTemp, double heaterKw, double targetTemp) {
        this.sensor = new TemperatureSensor(initialTemp);
        this.heater = new HeatingUnit(heaterKw);
        this.targetTemp = targetTemp;
    }

    public void regulate() {
        double curr = sensor.getCurrentTemp();
        if (curr < targetTemp - 0.5) {
            heater.setHeatingOn(true);
        } else if (curr >= targetTemp) {
            heater.setHeatingOn(false);
        }
    }

    @Override
    public String toString() {
        return String.format("Climate{current=%.1f°C, target=%.1f°C, %s}",
                sensor.getCurrentTemp(), targetTemp, heater);
    }
}
