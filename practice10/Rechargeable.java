package semester1.practice10;

interface Rechargeable {
    void chargeToFull();
}

class Laptop implements Rechargeable {
    private final String model;
    public Laptop(String model) { this.model = model; }
    @Override
    public void chargeToFull() { System.out.println(model + " заряджено до 100%."); }
}

class ElectricScooter implements Rechargeable {
    private final String model;
    public ElectricScooter(String model) { this.model = model; }
    @Override
    public void chargeToFull() { System.out.println(model + " заряджено до 100%."); }
}

class SmartWatch implements Rechargeable {
    private final String model;
    public SmartWatch(String model) { this.model = model; }
    @Override
    public void chargeToFull() { System.out.println(model + " заряджено до 100%."); }
}

class DesktopMonitor {
    private final String model;
    public DesktopMonitor(String model) { this.model = model; }
}

class WiredPrinter {
    private final String model;
    public WiredPrinter(String model) { this.model = model; }
}
