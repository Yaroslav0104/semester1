package semester1.practice09;

 abstract class AbstractFilter {
     private final String filterName;

     public AbstractFilter(String filterName) { this.filterName = filterName; }
     public abstract double processSample(double x);
 }

class AmplifierFilter extends AbstractFilter {
    private final double gain;

    public AmplifierFilter(double gain) {
        super("Amplifier");
        this.gain = gain;
    }

    @Override
    public double processSample(double x) { return x * gain; }
}

class ClippingFilter extends AbstractFilter {
    private final double threshold;

    public ClippingFilter(double threshold) {
        super("Clipper");
        this.threshold = Math.abs(threshold);
    }

    @Override
    public double processSample(double x) {
        return Math.max(-threshold, Math.min(threshold, x));
    }
}
