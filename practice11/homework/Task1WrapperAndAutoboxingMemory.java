package semester1.practice11.homework;
import java.util.ArrayList;
import java.util.List;

public class Task1WrapperAndAutoboxingMemory {
    public static void main(String[] args) {

        // 1. Дослідження IntegerCache та операторів == vs .equals()
        int[] testValues = {-128, -50, 0, 127, 128, 500, 2026};
        inspectIntegerCache(testValues);

        // 2. Демонстрація Autoboxing /Unboxing під капотом та захисту від null
        System.out.println("\n[2. AUTOBOXING / UNBOXING ПІД КАПОТОМ ТА ЗАХИСТ ВІД NULL]:");
        demonstrateAutoboxingUnderTheHood();

        // 3. Парсинг сирих пакетів телеметрії та пошук екстремумів через MAX_VALUE /MIN_VALUE
        System.out.println("\n[3. ПАРСИНГ РЯДКІВ (Integer.parseInt) ТА ЕКСТРЕМУМИ (MAX_VALUE / MIN_VALUE)]:");
        String[] rawPackets = {"  145 ", "-30", "ERR_404", "980", "", null, "2147483647", "-85"};
        List<Integer> validData = parseTelemetryStream(rawPackets);
        printExtremesAndStats(validData);
    }

    public static void inspectIntegerCache(int[] testValues) {
        System.out.println("[1. ЕКСПЕРИМЕНТ: INTEGER CACHE [-128..127] (== проти .equals())]:");
        for (int val : testValues) {

            Integer first = Integer.valueOf(val);
            Integer second = Integer.valueOf(val);

            boolean refEquals = (first == second);
            boolean valEquals = first.equals(second);

            String source = (val >= -128 && val <= 127) ? "IntegerCache" : "Новий об'єкт у Heap!";
            System.out.printf("  Значення: %5d | (==): %-5b | .equals(): %-5b | Джерело: %s%n",
                    val, refEquals, valEquals, source);
        }
    }

    public static void demonstrateAutoboxingUnderTheHood() {

        int primInt = 42;
        Integer boxedExplicit = Integer.valueOf(primInt);
        int unboxedExplicit = boxedExplicit.intValue();
        System.out.println("  Явне пакування: Integer.valueOf(" + primInt + ") -> " + boxedExplicit + " | Розпакування: .intValue() -> " + unboxedExplicit);

        Double boxedDouble = Double.valueOf(3.14);
        double unboxedDouble = boxedDouble.doubleValue();
        Boolean boxedBool = Boolean.valueOf(true);
        boolean unboxedBool = boxedBool.booleanValue();
        System.out.println("  Double [valueOf/doubleValue]: " + unboxedDouble + " | Boolean [valueOf/booleanValue]: " + unboxedBool);

        List<Integer> listWithNulls = new ArrayList<>();
        listWithNulls.add(45);
        listWithNulls.add(null);
        listWithNulls.add(-12);
        listWithNulls.add(88);
        listWithNulls.add(null);
        listWithNulls.add(102);

        System.out.println("  Вхідний список із датчиків (з null): " + listWithNulls);
        int sum = 0;
        for (int i = 0; i < listWithNulls.size(); i++) {
            Integer val = listWithNulls.get(i);
            if (val != null) {
                sum += val;
            } else {
                System.out.println("  ⚠️ Пропущено null-елемент на індексі " + i + " (запобігання NullPointerException при intValue()!)");
            }
        }
        System.out.println("  Сума валідних розпакованих елементів: " + sum);
    }

    public static List<Integer> parseTelemetryStream(String[] rawPackets) {
        System.out.println("  Початкові межі пошуку: min = Integer.MAX_VALUE (" + Integer.MAX_VALUE + "), max = Integer.MIN_VALUE (" + Integer.MIN_VALUE + ")");
        List<Integer> result = new ArrayList<>();

        for (String packet : rawPackets) {
            if (packet == null || packet.trim().isEmpty()) {
                System.out.println("Порожній або null-пакет відхилено");
                continue;
            }
            try {
                // Integer.parseInt повертає примітив int
                int parsed = Integer.parseInt(packet.trim());
                result.add(parsed);
            } catch (NumberFormatException e) {
                System.out.println("Пакет '" + packet.trim() + "' відхилено (NumberFormatException)");
            }
        }
        System.out.println("  Успішно розпізнаний список Integer: " + result);
        return result;
    }

    public static void printExtremesAndStats(List<Integer> validData) {
        if (validData.isEmpty()) {
            System.out.println("  Список порожній.");
            return;
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int val : validData) {
            if (val < min) min = val;
            if (val > max) max = val;
        }
        System.out.println("  Знайдений мінімум: " + min + " | Знайдений максимум: " + max);

        if (validData.contains(-30)) {
            validData.remove(Integer.valueOf(-30));
            System.out.println("  Після remove(Integer.valueOf(-30)) (за значенням): " + validData);
        }
    }
}
