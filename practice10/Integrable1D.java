package semester1.practice10;

interface Integrable1D {
    double evaluate(double x);

    default double integrateTrapezoid(double a, double b, int n) {
        double dx = (b - a) / n;
        double sum = 0.5 * (evaluate(a) + evaluate(b));
        for (int i = 1; i < n; i++) sum += evaluate(a + i * dx);
        return sum * dx;
    }
}

interface RootFindable {
    double findRootBisection(double left, double right, double eps);
}

abstract class AbstractAnalyticFunction implements Integrable1D {
}

class CubicFunction extends AbstractAnalyticFunction implements RootFindable {
    private final double a, b, c, d;

    public CubicFunction(double a, double b, double c, double d) {
        this.a = a; this.b = b; this.c = c; this.d = d;
    }

    @Override
    public double evaluate(double x) {
        return a * x * x * x + b * x * x + c * x + d;
    }

    @Override
    public double findRootBisection(double left, double right, double eps) {
        double l = left, r = right;
        while ((r - l) / 2.0 > eps) {
            double mid = (l + r) / 2.0;
            if (evaluate(mid) == 0.0) return mid;
            if (evaluate(l) * evaluate(mid) < 0) r = mid;
            else l = mid;
        }
        return (l + r) / 2.0;
    }
}
