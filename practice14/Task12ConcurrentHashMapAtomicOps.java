package semester1.practice14;

import java.util.concurrent.ConcurrentHashMap;

public class Task12ConcurrentHashMapAtomicOps {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> wordFreq = new ConcurrentHashMap<>();
        String[] tags = {"java", "map", "generics", "java", "big-o", "map", "java"};

        Integer firstInsert = wordFreq.putIfAbsent("kotlin", 1);
        Integer secondInsert = wordFreq.putIfAbsent("kotlin", 99);
        System.out.println("putIfAbsent 1-й раз: " + firstInsert + ", 2-й раз: " + secondInsert + ", значення: " + wordFreq.get("kotlin"));

        for (String tag : tags) {
            wordFreq.merge(tag, 1, Integer::sum);
        }
        System.out.println("Частоти після merge: " + wordFreq);

        wordFreq.compute("java", (k, v) -> v == null ? 0 : v * 10);
        System.out.println("Після compute для 'java' (*10): " + wordFreq.get("java"));
    }
}
