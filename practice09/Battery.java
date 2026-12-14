package semester1.practice09;

public class Battery {
    private final int capacityMah;
    private int chargePercent;

    public Battery(int capacityMah, int chargePercent) {
        this.capacityMah = capacityMah;
        this.chargePercent = Math.max(0, Math.min(100, chargePercent));
    }

    public void drain(int percent) {
        this.chargePercent = Math.max(0, this.chargePercent - Math.max(0, percent));
    }

    public void charge(int percent) {
        this.chargePercent = Math.min(100, this.chargePercent + Math.max(0, percent));
    }

    public int getChargePercent() { return chargePercent; }

    @Override
    public String toString() {
        return capacityMah + "mAh (" + chargePercent + "%)";
    }
}

class Display {
    private final double diagonalInches;
    private final int brightnessPercent;

    public Display(double diagonalInches, int brightnessPercent) {
        this.diagonalInches = diagonalInches;
        this.brightnessPercent = Math.max(10, Math.min(100, brightnessPercent));
    }

    public int getBrightnessPercent() { return brightnessPercent; }

    @Override
    public String toString() {
        return diagonalInches + "\" (" + brightnessPercent + "% ярк.)";
    }
}
