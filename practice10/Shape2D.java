package semester1.practice10;

abstract class Shape2D {
    public abstract double getArea();
    public abstract double getPerimeter();
}

class CircleShape extends Shape2D {
    private final double radius;

    public CircleShape(double radius) { this.radius = radius; }
    public double getDiameter() { return 2.0 * radius; }

    @Override
    public double getArea() { return Math.PI * radius * radius; }
    @Override
    public double getPerimeter() { return 2.0 * Math.PI * radius; }
}

class RectangleShape extends Shape2D {
    private final double width;
    private final double height;

    public RectangleShape(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getDiagonal() { return Math.hypot(width, height); }
    public boolean isSquare() { return Math.abs(width - height) < 1e-9; }

    @Override
    public double getArea() { return width * height; }
    @Override
    public double getPerimeter() { return 2.0 * (width + height); }
}

class EquilateralTriangleShape extends Shape2D {
    private final double side;

    public EquilateralTriangleShape(double side) { this.side = side; }

    @Override
    public double getArea() { return (Math.sqrt(3.0) / 4.0) * side * side; }
    @Override
    public double getPerimeter() { return 3.0 * side; }
}

