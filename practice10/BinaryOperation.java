package semester1.practice10;

abstract class BinaryOperation {
    public abstract double apply(double a, double b);
}
class AddOp extends BinaryOperation {
    @Override
    public double apply(double a, double b) { return a + b; }
}

class MultiplyOp extends BinaryOperation {
    @Override
    public double apply(double a, double b) { return a * b; }
}

class HypotenuseOp extends BinaryOperation {
    @Override
    public double apply(double a, double b) { return Math.hypot(a, b); }
}
