package semester1.practice09;
import java.util.Arrays;

public class DesktopPC {
    private final int psuMaxWatts;
    private final AbstractPcPart[] parts;
    private int partCount;

    public DesktopPC(int psuMaxWatts, int maxParts) {
        this.psuMaxWatts = psuMaxWatts;
        this.parts = new AbstractPcPart[maxParts];
        this.partCount = 0;
    }

    public void addPart(AbstractPcPart part) {
        if (part != null && partCount < parts.length) parts[partCount++] = part;
    }

    public boolean isPsuStable() {
        int totalWatts = 0;
        for (int i = 0; i < partCount; i++) totalWatts += parts[i].getPowerConsumptionWatts();
        return psuMaxWatts >= totalWatts * 1.2;
    }

    @Override
    public String toString() {
        return "DesktopPC{PSU=" + psuMaxWatts + "W, stable20%=" + isPsuStable() +
                ", parts=" + Arrays.toString(Arrays.copyOf(parts, partCount)) + "}";
    }
}
