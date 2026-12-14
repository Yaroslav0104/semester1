package semester1.practice11.homework;
import java.util.*;

public class Task3ListHierarchyAndSafeIterator {
    public static void main(String[] args) {

        List<String> rawLogs = List.of(
                "INFO: Auth OK",
                "CORRUPTED_PACKET_01",
                "   ERROR: DB Timeout  ",
                "DEBUG: Ping",
                "CORRUPTED_PACKET_02",
                "null-marker",
                "ERROR: Disk Full",
                "INFO: Logout"
        );

        List<String> arrayLogs = new ArrayList<>();
        for (String s : rawLogs) {
            arrayLogs.add(s.equals("null-marker") ? null : s);
        }

        List<String> linkedLogs = new LinkedList<>();
        for (String s : rawLogs) {
            linkedLogs.add(s.equals("null-marker") ? null : s);
        }

        System.out.println("Початковий потік логів (8 записів):\n  " + arrayLogs);

        // 1. Демонстрація аварійного падіння Fail-Fast Iterator (ConcurrentModificationException)
        System.out.println("\n[1. ДЕМОНСТРАЦІЯ ПАСТКИ FAIL-FAST У ЦИКЛІ FOR-EACH]:");
        demonstrateFailFastCrash(new ArrayList<>(arrayLogs));

        // 2. Поліморфна обробка ArrayList через безпечний Iterator та ListIterator
        System.out.println("\n[2. ПОЛІМОРФНА ОБРОБКА ARRAYLIST<STRING> ЧЕРЕЗ ITERATOR]:");
        int removedCount = purgeLogsByKeywordSafely(arrayLogs, "CORRUPTED");
        System.out.println("  -> Безпечно видалено пошкоджених/null записів через it.remove(): " + removedCount + " шт.");
        System.out.println("  -> Залишилося чистих логів: " + arrayLogs);

        enrichCriticalLogsWithListIterator(arrayLogs);
        System.out.println("  -> Модифікація через ListIterator (set + add після ERROR):\n     " + arrayLogs);

        // 3. Перевірка поліморфізму
        System.out.println("\n[3. ПОЛІМОРФНА ОБРОБКА LINKEDLIST<STRING> ТИМИ САМИМИ МЕТОДАМИ]:");
        purgeLogsByKeywordSafely(linkedLogs, "CORRUPTED");
        enrichCriticalLogsWithListIterator(linkedLogs);

        boolean isEqual = arrayLogs.equals(linkedLogs);
        System.out.println("  -> Передано LinkedList у ті самі методи List<String>...");
        System.out.println("  -> Результат LinkedList повністю збігається з ArrayList: " + isEqual + " (Розмір: " + linkedLogs.size() + ")");

        List<String> reversed = collectReverseOrder(linkedLogs);
        System.out.println("  -> Зворотний обхід через ListIterator (hasPrevious / previous):\n     " + reversed);
        System.out.println("=====================================================================");
    }

    public static void demonstrateFailFastCrash(List<String> logs) {
        System.out.println("Спроба викликати logs.remove() всередині циклу for-each...");
        try {
            for (String log : logs) {
                if (log != null && log.contains("CORRUPTED")) {
                    logs.remove(log);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Перехоплено ConcurrentModificationException! Причина: пряма зміна списку порушила modCount ітератора.");
        }
    }

    public static int purgeLogsByKeywordSafely(List<String> logs, String keyword) {
        Iterator<String> it = logs.iterator();
        int removed = 0;
        while (it.hasNext()) {
            String log = it.next();
            if (log == null || log.trim().isEmpty() || log.contains(keyword)) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public static void enrichCriticalLogsWithListIterator(List<String> logs) {
        ListIterator<String> listIt = logs.listIterator();
        while (listIt.hasNext()) {
            String log = listIt.next();
            if (log != null) {
                String trimmed = log.trim();
                listIt.set(trimmed);
                if (trimmed.startsWith("ERROR:")) {
                    listIt.add("[ALERT-TRIGGERED]");
                }
            }
        }
    }

    public static List<String> collectReverseOrder(List<String> logs) {
        List<String> result = new ArrayList<>();
        ListIterator<String> listIt = logs.listIterator(logs.size());
        while (listIt.hasPrevious()) {
            result.add(listIt.previous());
        }
        return result;
    }
}
