package semester1.practice13.homework;

import java.util.HashMap;

public class Task1StudentGradeBook {
    public static void main(String[] args) {
        StudentGradeBook book = new StudentGradeBook("Олександр Коваленко");

        System.out.println("================ ЕЛЕКТРОННИЙ ЖУРНАЛ СТУДЕНТА ================");
        System.out.println("Студент: " + book.getStudentName());

        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);

        if (!book.setGrade("Java", 120)) {
            System.out.println("  ⚠️ Відхилено некоректну оцінку: Java -> 120");
        }

        System.out.println("\n--- Стан до відсіву (" + book.getGradesCopy().size() + " предметів) ---");
        System.out.println("  • Середній бал:      " + String.format("%.2f", book.getAverageGrade()));
        System.out.println("  • Найкращий предмет: " + book.getBestSubject());
        System.out.println("  • Оцінка з \"Англійська\" (getOrDefault): " + book.getGrade("Англійська"));

        System.out.println("\n--- Очищення нескладених предметів (< 60) через Iterator ---");
        int removedCount = book.removeFailingSubjects(60);
        System.out.println(" Видалено предметів: " + removedCount);
        System.out.println("  • Залишилось предметів: " + book.getGradesCopy().size());
        System.out.println("  • Новий середній бал:   " + String.format("%.2f", book.getAverageGrade()));

        System.out.println("\n--- Перевірка захисної копії ---");
        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();
        System.out.println("  Розмір copy після clear(): " + copy.size() + " | Розмір у журналі: " + book.getGradesCopy().size() + " ✅");
        System.out.println("================================================================");
    }
}
