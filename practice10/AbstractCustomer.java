package semester1.practice10;

abstract class AbstractCustomer {
    private final String name;
    public AbstractCustomer(String name) { this.name = name; }
    public String getName() { return name; }
    public abstract double getDiscountPercent();
}

class RegularCustomer extends AbstractCustomer {
    public RegularCustomer(String name) { super(name); }
    @Override
    public double getDiscountPercent() { return 0.0; }
}

class StudentCustomer extends AbstractCustomer {
    public StudentCustomer(String name) { super(name); }
    @Override
    public double getDiscountPercent() { return 15.0; }
}

class VipCustomer extends AbstractCustomer {
    public VipCustomer(String name) { super(name); }
    @Override
    public double getDiscountPercent() { return 25.0; }
}

