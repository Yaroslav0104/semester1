package semester1.practice09;
import java.util.Arrays;

public class EncapsulatedPolynomial {
    private final double[] coeffs;

    public EncapsulatedPolynomial(double[] coeffs) {
        this.coeffs = (coeffs == null || coeffs.length == 0) ? new double[]{0.0} : Arrays.copyOf(coeffs, coeffs.length);
    }

    public int getDegree() { return coeffs.length - 1; }

    public double getCoefficient(int power) {
        return (power >= 0 && power < coeffs.length) ? coeffs[power] : 0.0;
    }

    public double evaluate(double x) {
        double result = 0.0;
        for (int i = coeffs.length - 1; i >= 0; i--) {
            result = result * x + coeffs[i];
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("P(x) = ");
        for (int i = coeffs.length - 1; i >= 0; i--) {
            sb.append(String.format("%.1f", coeffs[i]));
            if (i > 0) sb.append("x^").append(i).append(" + ");
        }
        return sb.toString();
    }
}
