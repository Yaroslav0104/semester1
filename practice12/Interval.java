package semester1.practice12;

import java.util.Objects;

public final class Interval implements Comparable<Interval>{
    private final double start;
    private final double end;

    public Interval(double start, double end) {
        if (start > end) {
            throw new IllegalArgumentException("start must be <= end");
        }
        this.start = start;
        this.end = end;
    }

    public double getStart() {
        return start;
    }

    public double getEnd() {
        return end;
    }

    public double length() {
        return end - start;
    }

    @Override
    public int compareTo(Interval other) {
        int cmp = Double.compare(this.start, other.start);
        if (cmp != 0) return cmp;
        return Double.compare(this.end, other.end);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Interval other)) return false;
        return Double.compare(start, other.start) == 0 && Double.compare(end, other.end) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }

    @Override
    public String toString() {
        return "[" + start + "; " + end + "]";
    }
}
