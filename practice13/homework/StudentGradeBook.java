package semester1.practice13.homework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class StudentGradeBook {
    private String studentName;
    private HashMap<String, Integer> grades = new HashMap<>();

    public StudentGradeBook(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentName() {
        return studentName;
    }

    public boolean setGrade(String subject, int score) {
        if (subject == null || subject.isBlank() || score < 0 || score > 100) {
            return false;
        }
        grades.put(subject, score);
        return true;
    }

    public int getGrade(String subject) {
        return grades.getOrDefault(subject, 0);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int score : grades.values()) {
            sum += score;
        }
        return (double) sum / grades.size();
    }

    public String getBestSubject() {
        if (grades.isEmpty()) {
            return "Немає";
        }
        String bestSubject = null;
        int maxScore = Integer.MIN_VALUE;
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            if (entry.getValue() > maxScore) {
                maxScore = entry.getValue();
                bestSubject = entry.getKey();
            }
        }
        return bestSubject + " (" + maxScore + ")";
    }

    public int removeFailingSubjects(int minPassScore) {
        int removed = 0;
        var it = grades.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() < minPassScore) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public HashMap<String, Integer> getGradesCopy() {
        return new HashMap<>(grades);
    }
}
