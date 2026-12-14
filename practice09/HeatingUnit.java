package semester1.practice09;

public class HeatingUnit {
    private boolean heatingOn;
    private final double powerKw;

    public HeatingUnit(double powerKw) {
        this.powerKw = powerKw;
        this.heatingOn = false;
    }

    public void setHeatingOn(boolean on) { this.heatingOn = on; }
    public boolean isHeatingOn() { return heatingOn; }

    @Override
    public String toString() {
        return "Heater[" + powerKw + "kW, active=" + heatingOn + "]";
    }
}
