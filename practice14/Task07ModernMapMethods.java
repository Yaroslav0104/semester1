package semester1.practice14;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task07ModernMapMethods {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Олег", 88);
        scores.put("Анна", 92);
        scores.put("Максим", 75);
        scores.put("Ірина", 81);

        System.out.println("Бал Олега: " + scores.getOrDefault("Олег", 0));
        System.out.println("Бал відсутнього студента: " + scores.getOrDefault("Тарас", 0));

        scores.putIfAbsent("Тарас", 70);
        scores.putIfAbsent("Олег", 50);

        Map<String, List<Integer>> studentGrades = new HashMap<>();
        studentGrades.computeIfAbsent("Олег", k -> new ArrayList<>()).add(90);
        studentGrades.computeIfAbsent("Олег", k -> new ArrayList<>()).add(95);

        scores.replaceAll((k, v) -> Math.min(100, v + 5));

        System.out.println("Бали після бонусу +5: " + scores);
        System.out.println("Списки оцінок через computeIfAbsent: " + studentGrades);
    }
}
