package semester1.practice08;

public class Gadget {
    private String brand;
    private double price;

    public Gadget(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Gadget{brand='" + brand + "', price=" + price + "}";
    }
}
