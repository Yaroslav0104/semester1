package semester1.practice13.homework;

public class Circle extends Shape{
    private final double radius;

    public Circle(String id, String color, double radius) {
        super(id, color);
        if (radius <= 0.0) {
            throw new IllegalArgumentException("Radius must be > 0");
        }
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public String getType() {
        return "Коло";
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}
