package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task07MapTraversalModes {
    public static void main(String[] args) {
        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Java", 95);
        grades.put("Алгоритми", 84);
        grades.put("Бази даних", 90);
        grades.put("Математика", 78);
        grades.put("Англійська", 88);

        System.out.println("Предмети (keySet): " + grades.keySet());

        int sum = 0;
        for (int g : grades.values()) {
            sum += g;
        }
        double avg = (double) sum / grades.size();
        System.out.println("Сума: " + sum + ", середній бал: " + avg);

        System.out.println("Таблиця (entrySet):");
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
