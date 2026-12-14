package semester1.practice09;
import java.util.Arrays;

public class SignalProcessor {
    private final AbstractFilter[] pipeline;
    private int filterCount;

    public SignalProcessor(int maxFilters) {
        this.pipeline = new AbstractFilter[maxFilters];
        this.filterCount = 0;
    }

    public void addFilter(AbstractFilter f) {
        if (f != null && filterCount < pipeline.length) pipeline[filterCount++] = f;
    }

    public double[] process(double[] signal) {
        if (signal == null) return new double[0];
        double[] copy = Arrays.copyOf(signal, signal.length);
        for (int i = 0; i < copy.length; i++) {
            for (int f = 0; f < filterCount; f++) {
                copy[i] = pipeline[f].processSample(copy[i]);
            }
        }
        return copy;
    }
}
