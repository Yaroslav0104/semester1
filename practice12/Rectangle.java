package semester1.practice12;

public class Rectangle extends AbstractShape implements Scalable{
    private double width;
    private double height;

    public Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public void scale(double factor) {
        this.width *= factor;
        this.height *= factor;
    }
}
