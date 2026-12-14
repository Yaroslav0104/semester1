package semester1.practice12;

public class Circle extends AbstractShape implements Scalable {
    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void scale(double factor) {
        this.radius *= Math.sqrt(factor);
    }
}
