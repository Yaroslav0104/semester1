package semester1.practice09;

public class UniversityCourse {
    private final String courseTitle;
    private final CourseModule[] modules;
    private int moduleCount;

    public UniversityCourse(String courseTitle, int maxModules) {
        this.courseTitle = courseTitle;
        this.modules = new CourseModule[maxModules];
        this.moduleCount = 0;
    }

    public void addModule(CourseModule m) {
        if (m != null && moduleCount < modules.length) modules[moduleCount++] = m;
    }

    public double getEctsCredits() {
        int hours = 0;
        for (int i = 0; i < moduleCount; i++) hours += modules[i].getTotalHours();
        return hours / 30.0;
    }

    public boolean isValidGradingScale() {
        double sum = 0;
        for (int i = 0; i < moduleCount; i++) sum += modules[i].getMaxScore();
        return Math.abs(sum - 100.0) < 1e-6;
    }

    @Override
    public String toString() {
        return String.format("Course['%s', ECTS=%.1f, valid100Scale=%b]",
                courseTitle, getEctsCredits(), isValidGradingScale());
    }
}
