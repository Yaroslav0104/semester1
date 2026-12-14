package semester1.practice08;

public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = Math.max(0.1, width);
        this.height = Math.max(0.1, height);
    }

    public double getArea() { return width * height; }

    @Override
    public String toString() {
        return "Rectangle{width=" + width + ", height=" + height + ", area=" + getArea() + "}";
    }
}
