package semester1.practice08;

public class Cat extends Animal {
    private boolean isIndoor;

    public Cat(String name, int age, double weight, boolean isIndoor) {
        super(name, age, weight);
        this.isIndoor = isIndoor;
    }

    public String purr() { return "Мур-мур..."; }

    @Override
    public String toString() {
        return "Cat{" + super.toString() + ", isIndoor=" + isIndoor + "}";
    }
}
