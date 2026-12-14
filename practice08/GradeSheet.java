package semester1.practice08;

public class GradeSheet {
    private String studentName;
    protected int[] grades;

    public GradeSheet(String studentName, int[] grades) {
        this.studentName = studentName;
        this.grades = grades;
    }

    public double calculateScore() {
        if (grades.length == 0) return 0;
        int sum = 0;
        for (int g : grades) sum += g;
        return (double) sum / grades.length;
    }

    @Override
    public String toString() {
        return String.format("GradeSheet{student='%s', score=%.2f}", studentName, calculateScore());
    }
}

class WeightedGradeSheet extends GradeSheet {
    private double[] weights;

    public WeightedGradeSheet(String studentName, int[] grades, double[] weights) {
        super(studentName, grades);
        this.weights = weights;
    }

    @Override
    public double calculateScore() {
        double weightedSum = 0;
        double totalWeight = 0;
        for (int i = 0; i < grades.length; i++) {
            weightedSum += grades[i] * weights[i];
            totalWeight += weights[i];
        }
        return (totalWeight == 0) ? 0 : weightedSum / totalWeight;
    }

    @Override
    public String toString() {
        return "Weighted" + super.toString();
    }
}
