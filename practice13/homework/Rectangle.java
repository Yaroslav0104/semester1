package semester1.practice13.homework;

public class Rectangle extends Shape{
    private final double width;
    private final double height;

    public Rectangle(String id, String color, double width, double height) {
        super(id, color);
        if (width <= 0.0 || height <= 0.0) {
            throw new IllegalArgumentException("Width and height must be > 0");
        }
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public String getType() {
        return "Прямокутник";
    }

    @Override
    public double getArea() {
        return width * height;
    }
}
