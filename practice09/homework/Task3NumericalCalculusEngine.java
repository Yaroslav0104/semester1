package semester1.practice09.homework;

import java.util.Arrays;

public class Task3NumericalCalculusEngine {

    public static void main(String[] args) {
        System.out.println("================ ЛАБОРАТОРІЯ ЧИСЕЛЬНОГО АНАЛІЗУ ================");

        // 1. Многочлен g(x) = x^2 + 1
        double[] rawCoeffs = {1.0, 0.0, 1.0};
        PolynomialFunction poly = new PolynomialFunction(rawCoeffs);
        rawCoeffs[0] = 999.0; // Перевірка захисного копіювання

        System.out.println("1. Многочлен " + poly);
        System.out.printf("   Значення g(2.0) = %.2f\n", poly.evaluate(2.0));
        System.out.printf("   Аналітична похідна g'(2.0) = %.6f | Чисельна = %.6f (Похибка: %.2e)\n",
                poly.analyticDerivative(2.0), poly.numericalDerivative(2.0), poly.getDerivativeError(2.0));
        System.out.printf("   Інтеграл на [0.00; 3.00] (метод трапецій, N=1000): %.4f (Точне значення: 12.0)\n",
                poly.integrateTrapezoidal(0.0, 3.0, 1000));

        // 2. Гармонічна функція f(x) = 2 * sin(1*x + 0)
        SineWaveFunction sine = new SineWaveFunction(2.0, 1.0, 0.0);
        System.out.println("\n2. Гармонічна функція " + sine);
        System.out.printf("   Інтеграл на [0.00; 3.1416] (N=1000): %.4f\n",
                sine.integrateTrapezoidal(0.0, Math.PI, 1000));

        // 3. Суперпозиція H(x) = f(g(x)) = 2 * sin(x^2 + 1)
        CompositeFunction1D composite = new CompositeFunction1D(sine, poly);
        double x = 1.5;
        System.out.println("\n3. Суперпозиція (Композиція об'єктів) H(x) = " + composite.getExpressionName() + ":");
        System.out.printf("   Точка x = %.2f:\n", x);
        System.out.printf("   -> H(1.50) = %.6f\n", composite.evaluate(x));
        System.out.printf("   -> Аналітична похідна H'(1.50) за правилом ланцюга: %.6f\n", composite.analyticDerivative(x));
        System.out.printf("   -> Чисельна похідна H'(1.50) через кінцеву різницю: %.6f\n", composite.numericalDerivative(x));
        System.out.printf("   -> Розбіжність між формулами: %.2e\n", composite.getDerivativeError(x));

        System.out.println("================================================================");
    }
}

abstract class AbstractFunction1D {
    private final String expressionName;

    public AbstractFunction1D(String expressionName) {
        this.expressionName = expressionName;
    }

    public String getExpressionName() {
        return expressionName;
    }

    public abstract double evaluate(double x);
    public abstract double analyticDerivative(double x);

    public final double numericalDerivative(double x) {
        double h = 1e-5;
        return (evaluate(x + h) - evaluate(x - h)) / (2.0 * h);
    }

    public final double getDerivativeError(double x) {
        return Math.abs(analyticDerivative(x) - numericalDerivative(x));
    }

    public final double integrateTrapezoidal(double a, double b, int intervals) {
        int n = (intervals <= 0) ? 1000 : intervals;
        double dx = (b - a) / n;
        double sum = 0.5 * (evaluate(a) + evaluate(b));
        for (int i = 1; i < n; i++) {
            sum += evaluate(a + i * dx);
        }
        return sum * dx;
    }

    @Override
    public String toString() {
        return expressionName;
    }
}

class PolynomialFunction extends AbstractFunction1D {
    private final double[] coefficients;

    public PolynomialFunction(double[] coefficients) {
        super(formatName(coefficients));
        this.coefficients = (coefficients == null || coefficients.length == 0)
                ? new double[]{0.0}
                : Arrays.copyOf(coefficients, coefficients.length);
    }

    private static String formatName(double[] c) {
        if (c == null || c.length == 0) return "0.00";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < c.length; i++) {
            if (i > 0) sb.append(" + ");
            sb.append(String.format("%.2f", c[i]));
            if (i == 1) sb.append("*x");
            else if (i > 1) sb.append("*x^").append(i);
        }
        return sb.toString();
    }

    public double[] getCoefficients() {
        return Arrays.copyOf(coefficients, coefficients.length);
    }

    @Override
    public double evaluate(double x) {
        double sum = 0.0;
        for (int i = 0; i < coefficients.length; i++) {
            sum += coefficients[i] * Math.pow(x, i);
        }
        return sum;
    }

    @Override
    public double analyticDerivative(double x) {
        double sum = 0.0;
        for (int i = 1; i < coefficients.length; i++) {
            sum += i * coefficients[i] * Math.pow(x, i - 1);
        }
        return sum;
    }
}

class SineWaveFunction extends AbstractFunction1D {
    private final double amplitude;
    private final double omega;
    private final double phase;

    public SineWaveFunction(double amplitude, double omega, double phase) {
        super(String.format("%.2f*sin(%.2f*x + %.2f)", amplitude, omega, phase));
        this.amplitude = amplitude;
        this.omega = omega;
        this.phase = phase;
    }

    @Override
    public double evaluate(double x) {
        return amplitude * Math.sin(omega * x + phase);
    }

    @Override
    public double analyticDerivative(double x) {
        return amplitude * omega * Math.cos(omega * x + phase);
    }
}

class CompositeFunction1D extends AbstractFunction1D {
    private final AbstractFunction1D outerFunction;
    private final AbstractFunction1D innerFunction;

    public CompositeFunction1D(AbstractFunction1D outerFunction, AbstractFunction1D innerFunction) {
        super("(" + outerFunction.getExpressionName() + " ∘ " + innerFunction.getExpressionName() + ")");
        this.outerFunction = outerFunction;
        this.innerFunction = innerFunction;
    }

    @Override
    public double evaluate(double x) {
        return outerFunction.evaluate(innerFunction.evaluate(x));
    }

    @Override
    public double analyticDerivative(double x) {
        double innerVal = innerFunction.evaluate(x);
        return outerFunction.analyticDerivative(innerVal) * innerFunction.analyticDerivative(x);
    }
}