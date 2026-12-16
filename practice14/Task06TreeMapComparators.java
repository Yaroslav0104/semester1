package semester1.practice14;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableMap;
import java.util.TreeMap;

public class Task06TreeMapComparators {
    public static void main(String[] args) {
        NavigableMap<Integer, String> leaderboard = new TreeMap<>(Collections.reverseOrder());
        leaderboard.put(1450, "CyberWolf");
        leaderboard.put(2480, "PixelQueen");
        leaderboard.put(1820, "ByteNinja");
        leaderboard.put(2100, "NovaStar");
        leaderboard.put(1290, "ShadowFox");

        System.out.println("Рейтинг за спаданням: " + leaderboard);
        System.out.println("Діапазон [2000..1500]: " + leaderboard.subMap(2000, true, 1500, true));

        TreeMap<String, Integer> byLengthThenAlpha = new TreeMap<>(
                Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder())
        );
        byLengthThenAlpha.put("kiwi", 4);
        byLengthThenAlpha.put("fig", 3);
        byLengthThenAlpha.put("plum", 4);
        byLengthThenAlpha.put("banana", 6);
        byLengthThenAlpha.put("ant", 3);

        System.out.println("Сортування за довжиною та алфавітом: " + byLengthThenAlpha);
    }
}
