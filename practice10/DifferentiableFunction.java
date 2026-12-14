package semester1.practice10;

abstract class DifferentiableFunction {
    public abstract double f(double x);

    public double derivativeAt(double x) {
        double h = 1e-5;
        return (f(x + h) - f(x - h)) / (2.0 * h);
    }
}
class QuadraticParabola extends DifferentiableFunction {
    private final double a, b, c;

    public QuadraticParabola(double a, double b, double c) {
        this.a = a; this.b = b; this.c = c;
    }

    @Override
    public double f(double x) { return a * x * x + b * x + c; }
}

class NaturalLogFunction extends DifferentiableFunction {
    private final double k;

    public NaturalLogFunction(double k) { this.k = k; }

    @Override
    public double f(double x) { return (x > 0) ? k * Math.log(x) : Double.NaN; }
}

class ExponentialGrowth extends DifferentiableFunction {
    private final double a, lambda;

    public ExponentialGrowth(double a, double lambda) {
        this.a = a; this.lambda = lambda;
    }

    @Override
    public double f(double x) { return a * Math.exp(lambda * x); }
}
