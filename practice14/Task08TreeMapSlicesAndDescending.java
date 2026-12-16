package semester1.practice14;

import java.util.NavigableMap;
import java.util.TreeMap;

public class Task08TreeMapSlicesAndDescending {
    public static void main(String[] args) {
        NavigableMap<Double, String> tariffs = new TreeMap<>();
        tariffs.put(99.0, "Start");
        tariffs.put(149.0, "Lite");
        tariffs.put(249.0, "Plus");
        tariffs.put(399.0, "Pro");
        tariffs.put(599.0, "Business");
        tariffs.put(899.0, "Enterprise");

        System.out.println("Бюджетні (< 300.0): " + tariffs.headMap(300.0, false));
        System.out.println("Преміум (>= 399.0): " + tariffs.tailMap(399.0, true));

        NavigableMap<Double, String> reversed = tariffs.descendingMap();
        reversed.put(199.0, "Smart");

        System.out.println("Зворотне представлення: " + reversed);
        System.out.println("Оригінал після зміни через descendingMap: " + tariffs);
    }
}
