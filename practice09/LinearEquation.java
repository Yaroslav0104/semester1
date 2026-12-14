package semester1.practice09;

public class LinearEquation {
    private final double a, b, c;

    public LinearEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public boolean isSatisfiedBy(double x, double y) {
        return Math.abs((a * x + b * y) - c) < 1e-6;
    }
}

class EquationSystem {
    private final LinearEquation[] equations;
    private int count;

    public EquationSystem(int maxEquations) {
        this.equations = new LinearEquation[maxEquations];
        this.count = 0;
    }

    public void addEquation(LinearEquation eq) {
        if (eq != null && count < equations.length) equations[count++] = eq;
    }

    public boolean checkSolution(double x, double y) {
        for (int i = 0; i < count; i++) {
            if (!equations[i].isSatisfiedBy(x, y)) return false;
        }
        return count > 0;
    }

    @Override
    public String toString() {
        return "EquationSystem{equationsCount=" + count + "}";
    }
}

