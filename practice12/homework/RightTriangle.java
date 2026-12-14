package semester1.practice12.homework;

public class RightTriangle extends Shape{
    private final double legA;
    private final double legB;

    public RightTriangle(String id, String color, double legA, double legB) {
        super(id, color);
        if (legA <= 0.0 || legB <= 0.0) {
            throw new IllegalArgumentException("Legs must be > 0");
        }
        this.legA = legA;
        this.legB = legB;
    }

    public double getLegA() {
        return legA;
    }

    public double getLegB() {
        return legB;
    }

    @Override
    public double getArea() {
        return (legA * legB) / 2.0;
    }

    @Override
    public double getPerimeter() {
        return legA + legB + Math.hypot(legA, legB);
    }

    @Override
    public String toString() {
        return "RightTriangle[" + getId() + ", " + getColor() + ", " + legA + "x" + legB + "]";
    }
}
