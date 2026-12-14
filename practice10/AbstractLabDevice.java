package semester1.practice10;

abstract class AbstractLabDevice {
    private final String inventoryCode;

    public AbstractLabDevice(String inventoryCode) { this.inventoryCode = inventoryCode; }
    public String getInventoryCode() { return inventoryCode; }
    public abstract void performMeasurement();
}
interface Calibratable {
    void calibrate(double referenceValue);
}

interface SelfDiagnostic {
    boolean runSelfCheck();
}

class ElectronicScale extends AbstractLabDevice implements Calibratable, SelfDiagnostic {
    public ElectronicScale(String inventoryCode) { super(inventoryCode); }

    @Override
    public void calibrate(double referenceValue) { System.out.println("Калібрування ваг на " + referenceValue + " г"); }
    @Override
    public boolean runSelfCheck() { return true; }
    @Override
    public void performMeasurement() { System.out.println("Електронні ваги [" + getInventoryCode() + "]: 154.23 г"); }
}

class GlassThermometer extends AbstractLabDevice {
    public GlassThermometer(String inventoryCode) { super(inventoryCode); }

    @Override
    public void performMeasurement() { System.out.println("Скляний термометр [" + getInventoryCode() + "]: 21.5 °C"); }
}

