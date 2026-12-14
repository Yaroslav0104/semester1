package semester1.practice09;

public class ClosedInterval {
    private double start;
    private double end;

    public ClosedInterval(double start, double end) {
        resize(start, end);
    }

    public void resize(double newStart, double newEnd) {
        if (newStart <= newEnd) {
            this.start = newStart;
            this.end = newEnd;
        } else {
            this.start = newEnd;
            this.end = newStart;
        }
    }

    public double getLength() { return end - start; }
    public double getMidpoint() { return (start + end) / 2.0; }
    public boolean overlaps(ClosedInterval other) {
        return other != null && this.start <= other.end && other.start <= this.end;
    }

    @Override
    public String toString() {
        return String.format("[%.2f; %.2f] (центр: %.2f, довжина: %.2f)", start, end, getMidpoint(), getLength());
    }
}
