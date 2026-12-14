package semester1.practice10.homework;
import java.util.Arrays;

interface Evaluable1D {
    double EPSILON = 1e-7;
    double evaluate(double x);
}

interface Integrable1D extends Evaluable1D {
    default double integrateSimpson(double a, double b, int evenSteps) {
        int n = (evenSteps < 2) ? 100 : evenSteps;
        if (n % 2 != 0) {
            n++;
        }
        double h = (b - a) / n;
        double sum = evaluate(a) + evaluate(b);

        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            double weight = (i % 2 == 0) ? 2.0 : 4.0;
            sum += weight * evaluate(x);
        }
        return (h / 3.0) * sum;
    }
}

interface Differentiable1D extends Evaluable1D {
    double derivative(double x);

    default double numericalDerivative(double x) {
        double h = 1e-5;
        return (evaluate(x + h) - evaluate(x - h)) / (2.0 * h);
    }
}

interface NewtonRootFindable extends Differentiable1D {
    default double findRootNewton(double initialGuess, int maxIterations) {
        double x = initialGuess;
        int limit = Math.max(1, maxIterations);
        for (int i = 0; i < limit; i++) {
            double fx = evaluate(x);
            if (Math.abs(fx) <= EPSILON) {
                break;
            }
            double dfx = derivative(x);
            if (Math.abs(dfx) < 1e-12) {
                break;
            }
            x = x - fx / dfx;
        }
        return x;
    }
}

abstract class AbstractMathFunction implements Integrable1D {
    private final String formulaTitle;

    public AbstractMathFunction(String formulaTitle) {
        this.formulaTitle = formulaTitle;
    }

    public final String getFormulaTitle() {
        return formulaTitle;
    }
}

final class PolynomialFunction extends AbstractMathFunction implements NewtonRootFindable {
    private final double[] coeffs;

    public PolynomialFunction(double[] coeffs) {
        super(formatPolynomial(coeffs));
        this.coeffs = (coeffs == null || coeffs.length == 0)
                ? new double[]{0.0}
                : Arrays.copyOf(coeffs, coeffs.length);
    }

    public double[] getCoefficients() {
        return Arrays.copyOf(coeffs, coeffs.length);
    }

    @Override
    public double evaluate(double x) {
        double result = 0.0;
        for (int i = coeffs.length - 1; i >= 0; i--) {
            result = result * x + coeffs[i];
        }
        return result;
    }

    @Override
    public double derivative(double x) {
        double result = 0.0;
        for (int i = coeffs.length - 1; i >= 1; i--) {
            result = result * x + i * coeffs[i];
        }
        return result;
    }

    private static String formatPolynomial(double[] c) {
        if (c == null || c.length == 0) return "P(x) = 0.00";
        StringBuilder sb = new StringBuilder("P(x) = ");
        for (int i = 0; i < c.length; i++) {
            if (i > 0) sb.append(" + ");
            sb.append(String.format("%.2f", c[i]));
            if (i == 1) sb.append("*x");
            else if (i > 1) sb.append("*x^").append(i);
        }
        return sb.toString();
    }
}

class DampedHarmonyFunction extends AbstractMathFunction implements NewtonRootFindable {
    private final double amplitude;
    private final double decayRate;
    private final double omega;

    public DampedHarmonyFunction(double amplitude, double decayRate, double omega) {
        super(String.format("D(x) = %.2f * exp(-%.2f*x) * cos(%.2f*x)", amplitude, decayRate, omega));
        this.amplitude = amplitude;
        this.decayRate = decayRate;
        this.omega = omega;
    }

    @Override
    public double evaluate(double x) {
        return amplitude * Math.exp(-decayRate * x) * Math.cos(omega * x);
    }

    @Override
    public double derivative(double x) {
        double expTerm = Math.exp(-decayRate * x);
        double cosTerm = Math.cos(omega * x);
        double sinTerm = Math.sin(omega * x);
        return -amplitude * expTerm * (decayRate * cosTerm + omega * sinTerm);
    }
}

class StepHeavisideFunction extends AbstractMathFunction {
    private final double threshold;
    private final double lowValue;
    private final double highValue;

    public StepHeavisideFunction(double threshold, double lowValue, double highValue) {
        super(String.format("Step(x) = {%.1f при x < %.1f; %.1f при x >= %.1f}", lowValue, threshold, highValue, threshold));
        this.threshold = threshold;
        this.lowValue = lowValue;
        this.highValue = highValue;
    }

    @Override
    public double evaluate(double x) {
        return (x < threshold) ? lowValue : highValue;
    }
}
