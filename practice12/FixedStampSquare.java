package semester1.practice12;

public final class FixedStampSquare extends AbstractShape {
    private final double side;

    public FixedStampSquare(String name, double side) {
        super(name);
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }
}
