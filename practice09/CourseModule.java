package semester1.practice09;

public class CourseModule {
    private final String topic;
    private final int lectureHours;
    private final int practiceHours;
    private final double maxScore;

    public CourseModule(String topic, int lectureHours, int practiceHours, double maxScore) {
        this.topic = topic;
        this.lectureHours = lectureHours;
        this.practiceHours = practiceHours;
        this.maxScore = maxScore;
    }

    public int getTotalHours() { return lectureHours + practiceHours; }
    public double getMaxScore() { return maxScore; }
}
