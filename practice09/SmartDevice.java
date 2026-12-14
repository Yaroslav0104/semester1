package semester1.practice09;

public class SmartDevice {
    private final String name;
    private final Battery battery;
    private final Display display;
    private boolean poweredOn;

    public SmartDevice(String name, int capacityMah, int charge, double diag, int brightness) {
        this.name = name;
        this.battery = new Battery(capacityMah, charge);
        this.display = new Display(diag, brightness);
        this.poweredOn = battery.getChargePercent() > 0;
    }

    public void watchVideo(int minutes) {
        if (!poweredOn || minutes <= 0) return;
        int rate = (display.getBrightnessPercent() > 70) ? 2 : 1;
        int drained = (minutes / 10) * rate;
        battery.drain(drained);
        if (battery.getChargePercent() == 0) poweredOn = false;
    }

    @Override
    public String toString() {
        return String.format("SmartDevice{name='%s', on=%b, bat=%s, disp=%s}", name, poweredOn, battery, display);
    }
}
