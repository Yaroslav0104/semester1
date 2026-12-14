package semester1.practice09;

abstract class AbstractSequence {
    private final String title;

    public AbstractSequence(String title) { this.title = title; }
    public abstract double getTerm(int index);

    public double sumFirstN(int n) {
        double sum = 0.0;
        for (int i = 1; i <= n; i++) sum += getTerm(i);
        return sum;
    }

    @Override
    public String toString() { return title; }
}
class HarmonicSequence extends AbstractSequence {
    public HarmonicSequence(String title) { super(title); }

    @Override
    public double getTerm(int index) { return (index >= 1) ? 1.0 / index : 0.0; }
}

class SquareNumbersSequence extends AbstractSequence {
    public SquareNumbersSequence(String title) { super(title); }

    @Override
    public double getTerm(int index) { return (index >= 1) ? (double) index * index : 0.0; }
}


