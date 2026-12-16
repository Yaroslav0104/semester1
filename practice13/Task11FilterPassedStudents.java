package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task11FilterPassedStudents {
    public static HashMap<String, Integer> filterPassed(HashMap<String, Integer> all, int minScore) {
        HashMap<String, Integer> passed = new HashMap<>();
        for (Map.Entry<String, Integer> entry : all.entrySet()) {
            if (entry.getValue() >= minScore) {
                passed.put(entry.getKey(), entry.getValue());
            }
        }
        return passed;
    }

    public static void main(String[] args) {
        HashMap<String, Integer> results = new HashMap<>();
        results.put("Коваленко", 85);
        results.put("Шевченко", 52);
        results.put("Бондар", 74);
        results.put("Ткаченко", 45);
        results.put("Мельник", 91);
        results.put("Кравченко", 60);
        results.put("Бойко", 58);

        HashMap<String, Integer> passed = filterPassed(results, 60);
        System.out.println("Розмір вихідної мапи: " + results.size());
        System.out.println("Склали іспит (>= 60): " + passed);
    }
}
