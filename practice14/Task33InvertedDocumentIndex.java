package semester1.practice14;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Task33InvertedDocumentIndex {
    private final Map<String, Set<Integer>> index = new HashMap<>();

    public void indexDocuments(Map<Integer, String> docs) {
        for (Map.Entry<Integer, String> entry : docs.entrySet()) {
            int docId = entry.getKey();
            String[] tokens = entry.getValue().toLowerCase().split("\\W+");
            for (String token : tokens) {
                if (!token.isEmpty()) {
                    index.computeIfAbsent(token, k -> new TreeSet<>()).add(docId);
                }
            }
        }
    }

    public Set<Integer> searchWord(String word) {
        if (word == null) {
            return new TreeSet<>();
        }
        Set<Integer> found = index.get(word.trim().toLowerCase());
        return found == null ? new TreeSet<>() : new TreeSet<>(found);
    }

    public static void main(String[] args) {
        Map<Integer, String> docs = new LinkedHashMap<>();
        docs.put(1, "Java Map and HashMap tutorial");
        docs.put(2, "TreeMap and LinkedHashMap in Java");
        docs.put(3, "Big-O complexity and HashMap performance");
        docs.put(4, "Generics in Java collections");

        Task33InvertedDocumentIndex engine = new Task33InvertedDocumentIndex();
        engine.indexDocuments(docs);

        System.out.println("Документи зі словом 'java': " + engine.searchWord("java"));
        System.out.println("Документи зі словом 'hashmap': " + engine.searchWord("HashMap"));
    }
}
