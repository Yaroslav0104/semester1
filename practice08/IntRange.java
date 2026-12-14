package semester1.practice08;

public class IntRange {
    private int min;
    private int max;

    public IntRange(int min, int max) {
        setBounds(min, max);
    }

    public void setBounds(int a, int b) {
        if (a <= b) {
            this.min = a;
            this.max = b;
        } else {
            this.min = b;
            this.max = a;
        }
    }

    public boolean contains(int value) { return value >= min && value <= max; }
    public int getLength() { return max - min; }

    @Override
    public String toString() {
        return "[" + min + " .. " + max + "] (довжина: " + getLength() + ")";
    }
}
