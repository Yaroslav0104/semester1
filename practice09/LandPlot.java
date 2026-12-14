package semester1.practice09;

public class LandPlot {
    private final double totalPlotAreaM2;
    private final AbstractShape[] structures;
    private int count;

    public LandPlot(double totalPlotAreaM2, int maxStructures) {
        this.totalPlotAreaM2 = totalPlotAreaM2;
        this.structures = new AbstractShape[maxStructures];
        this.count = 0;
    }

    public double getBuiltArea() {
        double sum = 0;
        for (int i = 0; i < count; i++) sum += structures[i].getArea();
        return sum;
    }

    public boolean addStructure(AbstractShape s) {
        if (s != null && count < structures.length && (getBuiltArea() + s.getArea() <= totalPlotAreaM2 * 0.60)) {
            structures[count++] = s;
            return true;
        }
        return false;
    }

    public double getFreeGreenArea() {
        return totalPlotAreaM2 - getBuiltArea();
    }

    @Override
    public String toString() {
        return String.format("LandPlot{total=%.2f м², built=%.2f м², green=%.2f м²}",
                totalPlotAreaM2, getBuiltArea(), getFreeGreenArea());
    }
}
