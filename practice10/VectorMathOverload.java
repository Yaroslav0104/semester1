package semester1.practice10;

class VectorMathOverload {
    public double norm(double x) { return Math.abs(x); }
    public double norm(double x, double y) { return Math.hypot(x, y); }
    public double norm(double[] v) {
        double sum = 0;
        for (double val : v) sum += val * val;
        return Math.sqrt(sum);
    }
}
