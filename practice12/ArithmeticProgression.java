package semester1.practice12;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArithmeticProgression implements Iterable<Double>{
    private final double first;
    private final double step;
    private final int count;

    public ArithmeticProgression(double first, double step, int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count must be >= 0");
        }
        this.first = first;
        this.step = step;
        this.count = count;
    }

    public double analyticalSum() {
        return count * (2.0 * first + (count - 1) * step) / 2.0;
    }

    @Override
    public Iterator<Double> iterator() {
        return new Iterator<>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < count;
            }

            @Override
            public Double next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                double value = first + index * step;
                index++;
                return value;
            }
        };
    }
}
