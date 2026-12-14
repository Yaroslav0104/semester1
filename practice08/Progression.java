package semester1.practice08;
import java.util.Arrays;

public class Progression {
    protected double firstTerm;
    protected double step;

    public Progression(double firstTerm, double step) {
        this.firstTerm = firstTerm;
        this.step = step;
    }

    public double getTerm(int n) { return firstTerm; }

    public double[] generateFirstN(int n) {
        double[] seq = new double[n];
        for (int i = 1; i <= n; i++) {
            seq[i - 1] = getTerm(i);
        }
        return seq;
    }

    @Override
    public String toString() {
        return Arrays.toString(generateFirstN(5));
    }
}

class ArithmeticProgression extends Progression {
    public ArithmeticProgression(double firstTerm, double step) {
        super(firstTerm, step);
    }

    @Override
    public double getTerm(int n) {
        return firstTerm + (n - 1) * step;
    }

    @Override
    public String toString() {
        return "Arithmetic (a1=" + firstTerm + ", d=" + step + "): " + super.toString();
    }
}

class GeometricProgression extends Progression {
    public GeometricProgression(double firstTerm, double step) {
        super(firstTerm, step);
    }

    @Override
    public double getTerm(int n) {
        return firstTerm * Math.pow(step, n - 1);
    }

    @Override
    public String toString() {
        return "Geometric (b1=" + firstTerm + ", q=" + step + "): " + super.toString();
    }
}
