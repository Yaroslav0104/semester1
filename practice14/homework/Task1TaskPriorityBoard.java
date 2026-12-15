package semester1.practice14.homework;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Task1TaskPriorityBoard {
    public static void main(String[] args) {
        TaskPriorityBoard priorityBoard = new TaskPriorityBoard();

        priorityBoard.addTask(Priority.LOW, "Оновити README проєкту");
        priorityBoard.addTask(Priority.LOW, "Очистити старі логи [DONE]");
        priorityBoard.addTask(Priority.MEDIUM, "Додати unit-тести для сервісу");
        priorityBoard.addTask(Priority.MEDIUM, "Налаштувати GitHub Actions [DONE]");
        priorityBoard.addTask(Priority.HIGH, "Оптимізувати SQL-запит");
        priorityBoard.addTask(Priority.HIGH, "Виправити баг авторизації [DONE]");
        priorityBoard.addTask(Priority.CRITICAL, "Усунути витік пам'яті на проді");
        priorityBoard.addTask(Priority.CRITICAL, "Відновити резервну копію БД [DONE]");

        System.out.println("================ ДОШКА ПРІОРИТЕТІВ ЗАДАЧ (ENUMMAP + ITERATOR) ================");
        priorityBoard.printBoard("[1. ПОЧАТКОВИЙ СТАН ДОШКИ (ПОРЯДОК ENUM: LOW -> CRITICAL)]:");
        System.out.println("  Загальна кількість задач на дошці: " + priorityBoard.getTotalTasksCount());

        System.out.println("\n[2. ПЕРЕВІРКА ЗАБОРОНИ NULL-КЛЮЧА В ENUMMAP]:");
        System.out.println("  ❌ Спроба виконати board.put(null, ...):");
        EnumMap<Priority, ArrayList<String>> rawMap = priorityBoard.getBoardCopy();
        try {
            rawMap.put(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println("  ⚡ Перехоплено NullPointerException! EnumMap не дозволяє null-ключі (індексація за enum.ordinal()).");
        }

        System.out.println("\n[3. БЕЗПЕЧНЕ ОЧИЩЕННЯ ВИКОНАНИХ ЗАДАЧ ([DONE]) ЧЕРЕЗ ITERATOR.REMOVE()]:");
        EnumMap<Priority, ArrayList<String>> targetBoard = new EnumMap<>(Priority.class);
        for (Priority p : Priority.values()) {
            targetBoard.put(p, new ArrayList<>());
        }
        targetBoard.get(Priority.LOW).add("Оновити README проєкту");
        targetBoard.get(Priority.LOW).add("Очистити старі логи [DONE]");
        targetBoard.get(Priority.MEDIUM).add("Додати unit-тести для сервісу");
        targetBoard.get(Priority.MEDIUM).add("Налаштувати GitHub Actions [DONE]");
        targetBoard.get(Priority.HIGH).add("Оптимізувати SQL-запит");
        targetBoard.get(Priority.HIGH).add("Виправити баг авторизації [DONE]");
        targetBoard.get(Priority.CRITICAL).add("Усунути витік пам'яті на проді");
        targetBoard.get(Priority.CRITICAL).add("Відновити резервну копію БД [DONE]");

        int removed = TaskPriorityBoard.removeCompletedTasks(targetBoard);
        System.out.println("  Всього очищено виконаних задач: " + removed);

        System.out.println("\n[4. АКТУАЛЬНИЙ СТАН ДОШКИ ПІСЛЯ ОЧИЩЕННЯ]:");
        int remaining = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : targetBoard.entrySet()) {
            Priority p = entry.getKey();
            ArrayList<String> tasks = entry.getValue();
            remaining += tasks.size();
            String padded = String.format("%-10s", "[" + p + "]");
            System.out.println("  " + padded + " (" + tasks.size() + " шт.): " + tasks);
        }
        System.out.println("  Залишилося активних задач: " + remaining);
        System.out.println("===============================================================================");
    }
}
