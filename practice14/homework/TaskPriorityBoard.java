package semester1.practice14.homework;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

enum Priority {
    LOW, MEDIUM, HIGH, CRITICAL
}

class TaskPriorityBoard {
    private final EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);

    public TaskPriorityBoard() {
        for (Priority p : Priority.values()) {
            board.put(p, new ArrayList<>());
        }
    }

    public void addTask(Priority priority, String task) {
        if (priority == null || task == null) {
            return;
        }
        ArrayList<String> list = board.getOrDefault(priority, new ArrayList<>());
        list.add(task);
        board.put(priority, list);
    }

    public int getTasksCount(Priority priority) {
        return board.getOrDefault(priority, new ArrayList<>()).size();
    }

    public int getTotalTasksCount() {
        int total = 0;
        for (ArrayList<String> list : board.values()) {
            total += list.size();
        }
        return total;
    }

    public EnumMap<Priority, ArrayList<String>> getBoardCopy() {
        EnumMap<Priority, ArrayList<String>> copy = new EnumMap<>(Priority.class);
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            copy.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }
        return copy;
    }

    public void printBoard(String header) {
        System.out.println(header);
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            Priority p = entry.getKey();
            ArrayList<String> tasks = entry.getValue();
            String padded = String.format("%-10s", "[" + p + "]");
            System.out.println("  " + padded + " (" + tasks.size() + " шт.): " + tasks);
        }
    }

    public static int removeCompletedTasks(EnumMap<Priority, ArrayList<String>> board) {
        int removedCount = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            Priority priority = entry.getKey();
            List<String> tasks = entry.getValue();
            String padded = String.format("%-10s", "[" + priority + "]");
            Iterator<String> it = tasks.iterator();
            while (it.hasNext()) {
                String task = it.next();
                if (task.contains("[DONE]")) {
                    it.remove();
                    removedCount++;
                    System.out.println("  🗑️ " + padded + " Видалено через Iterator.remove(): " + task);
                }
            }
        }
        return removedCount;
    }
}
