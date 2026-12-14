package semester1.practice12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

public class practice12 {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();
        task11();
        task12();
        task13();
        task14();
        task15();
        task16();
        task17();
        task18();
        task19();
        task20();
        task21();
        task22();
        task23();
        task24();
        task25();
        task26();
        task27();
        task28();
        task29();
        task30();
        task31();
        task32();
        task33();
        task34();
        task35();
        task36();
        task37();
        task38();
        task39();
        runFinalSummary();
    }

    // === Завдання 1 ===
    public static void task1() {
        Set<String> langs = new HashSet<>();
        System.out.println(langs.add("Java"));
        System.out.println(langs.add("Python"));
        System.out.println(langs.add("C++"));
        System.out.println(langs.add("Java"));
        System.out.println(langs.add("Kotlin"));
        System.out.println(langs.add("Python"));
        System.out.println("Size: " + langs.size());
        System.out.println("Contains Java: " + langs.contains("Java"));
        System.out.println("Contains Rust: " + langs.contains("Rust"));
        langs.remove("C++");
        System.out.println("Final set: " + langs);
    }

    // === Завдання 2 ===
    public static void task2() {
        String[] cities = {"Львів", "Київ", "Одеса", "Дніпро", "Харків", "Київ", "Львів", "Чернівці"};
        Set<String> hashSet = new HashSet<>(Arrays.asList(cities));
        Set<String> linkedHashSet = new LinkedHashSet<>(Arrays.asList(cities));
        Set<String> treeSet = new TreeSet<>(Arrays.asList(cities));
        System.out.println("HashSet: " + hashSet);
        System.out.println("LinkedHashSet: " + linkedHashSet);
        System.out.println("TreeSet: " + treeSet);
        // HashSet виводить елементи у довільному порядку відповідно до хеш-кодів і бакетів, LinkedHashSet зберігає порядок першого додавання, а TreeSet автоматично сортує рядки в алфавітному порядку.
    }

    // === Завдання 3 ===
    public static List<String> deduplicatePreserveOrder(List<String> input) {
        return new ArrayList<>(new LinkedHashSet<>(input));
    }

    public static void task3() {
        List<String> rawLogs = List.of(
                "192.168.1.10", "10.0.0.1", "192.168.1.10", "172.16.0.5",
                "10.0.0.2", "192.168.1.10", "8.8.8.8", "10.0.0.1",
                "192.168.1.20", "8.8.4.4", "172.16.0.5", "10.0.0.3"
        );
        List<String> uniqueLogs = deduplicatePreserveOrder(rawLogs);
        int removedDuplicates = rawLogs.size() - uniqueLogs.size();
        System.out.println("Before: " + rawLogs.size() + ", After: " + uniqueLogs.size() + ", Removed duplicates: " + removedDuplicates);
        System.out.println("Unique IPs: " + uniqueLogs);
    }

    // === Завдання 4 ===
    public static String findFirstDuplicate(List<String> ids) {
        Set<String> seen = new HashSet<>();
        for (String id : ids) {
            if (!seen.add(id)) {
                return id;
            }
        }
        return null;
    }

    public static void task4() {
        List<String> withDup = List.of("R-101", "R-102", "R-105", "R-102", "R-108", "R-105");
        List<String> allUnique = List.of("R-201", "R-202", "R-203", "R-204");
        System.out.println("First duplicate (withDup): " + findFirstDuplicate(withDup));
        System.out.println("First duplicate (allUnique): " + findFirstDuplicate(allUnique));
    }

    // === Завдання 5 ===
    public static void task5() {
        String text = "Java is fast, Java is safe! Collections: List, Set, and Iterator.";
        String cleaned = text.replaceAll("[^a-zA-Z0-9\\s]", "").toLowerCase().trim();
        String[] words = cleaned.split("\\s+");
        TreeSet<String> uniqueWords = new TreeSet<>(Arrays.asList(words));
        int total = words.length;
        int unique = uniqueWords.size();
        double diversityPercent = (double) unique / total * 100.0;
        System.out.println("Total words: " + total);
        System.out.println("Unique words: " + unique);
        System.out.println("First word: " + uniqueWords.first());
        System.out.println("Last word: " + uniqueWords.last());
        System.out.println("Lexical diversity: " + String.format("%.2f", diversityPercent) + "%");
    }

    // === Завдання 6 ===
    public static boolean registerPromoCode(Set<String> activeCodes, String code) {
        if (code == null || code.isBlank()) {
            return false;
        }
        return activeCodes.add(code.trim().toUpperCase());
    }

    public static void task6() {
        Set<String> hs = new HashSet<>();
        hs.add(null);
        hs.add(null);
        System.out.println("HashSet with null size: " + hs.size());

        Set<String> lhs = new LinkedHashSet<>();
        lhs.add(null);
        lhs.add(null);
        System.out.println("LinkedHashSet with null size: " + lhs.size());

        Set<String> ts = new TreeSet<>();
        try {
            ts.add(null);
        } catch (NullPointerException e) {
            System.out.println("TreeSet threw NullPointerException on null add");
        }

        Set<String> promos = new HashSet<>();
        System.out.println(registerPromoCode(promos, "spring2026"));
        System.out.println(registerPromoCode(promos, "SPRING2026"));
        System.out.println(registerPromoCode(promos, "  "));
        System.out.println(registerPromoCode(promos, null));
        System.out.println("Active promos: " + promos);
    }

    // === Завдання 7 ===
    public static void task7() {
        NavigableSet<Double> temperatures = new TreeSet<>(List.of(
                -4.5, 0.0, 12.3, 18.7, 22.1, 25.0, 31.4, 36.6, 40.2, 15.5
        ));
        System.out.println("Min: " + temperatures.first() + ", Max: " + temperatures.last());
        System.out.println("Below 20.0: " + temperatures.headSet(20.0));
        System.out.println("Range [15.0; 32.0): " + temperatures.subSet(15.0, 32.0));
        System.out.println("From 25.0: " + temperatures.tailSet(25.0));
        System.out.println("Floor 20.0: " + temperatures.floor(20.0) + ", Ceiling 20.0: " + temperatures.ceiling(20.0));
    }

    // === Завдання 8 ===
    public static void task8() {
        int n = 100_000;
        List<Integer> arrayList = new ArrayList<>(n);
        Set<Integer> hashSet = new HashSet<>(n);
        for (int i = 0; i < n; i++) {
            arrayList.add(i);
            hashSet.add(i);
        }

        List<Integer> queries = new ArrayList<>(10_000);
        for (int i = 0; i < 10_000; i++) {
            if (i % 2 == 0) {
                queries.add(90_000 + (i % 10_000));
            } else {
                queries.add(200_000 + i);
            }
        }

        long startList = System.nanoTime();
        for (Integer q : queries) {
            arrayList.contains(q);
        }
        long elapsedListNs = System.nanoTime() - startList;

        long startSet = System.nanoTime();
        for (Integer q : queries) {
            hashSet.contains(q);
        }
        long elapsedSetNs = System.nanoTime() - startSet;

        double listMs = elapsedListNs / 1_000_000.0;
        double setMs = elapsedSetNs / 1_000_000.0;
        double speedup = (double) elapsedListNs / Math.max(1L, elapsedSetNs);

        System.out.println("ArrayList contains time: " + String.format("%.3f", listMs) + " ms");
        System.out.println("HashSet contains time: " + String.format("%.3f", setMs) + " ms");
        System.out.println("HashSet speedup factor: " + String.format("%.2f", speedup) + "x");
    }

    // === Завдання 9 ===
    public static void task9() {
        Set<Integer> a = new HashSet<>(Set.of(1, 2, 3, 4, 5));
        Set<Integer> b = new HashSet<>(Set.of(4, 5, 6, 7, 8));
        System.out.println("Union: " + SetMathUtils.union(a, b));
        System.out.println("Intersection: " + SetMathUtils.intersection(a, b));
        System.out.println("Difference (A \\ B): " + SetMathUtils.difference(a, b));
        System.out.println("Symmetric difference: " + SetMathUtils.symmetricDifference(a, b));
        System.out.println("Original A: " + a + ", Original B: " + b);
    }

    // === Завдання 10 ===
    public static double jaccardSimilarity(Set<String> a, Set<String> b) {
        if (a.isEmpty() && b.isEmpty()) {
            return 1.0;
        }
        Set<String> inter = SetMathUtils.intersection(a, b);
        Set<String> uni = SetMathUtils.union(a, b);
        if (uni.isEmpty()) {
            return 1.0;
        }
        return (double) inter.size() / uni.size();
    }

    public static void task10() {
        Set<String> vacancy = Set.of("Java", "SQL", "Git", "Docker", "Spring");
        Map<String, Set<String>> candidates = Map.of(
                "Candidate 1", Set.of("Java", "SQL", "Git", "Python"),
                "Candidate 2", Set.of("Java", "Spring", "Docker"),
                "Candidate 3", Set.of("Python", "C++")
        );

        for (Map.Entry<String, Set<String>> entry : candidates.entrySet()) {
            double simPercent = jaccardSimilarity(entry.getValue(), vacancy) * 100.0;
            Set<String> missing = SetMathUtils.difference(vacancy, entry.getValue());
            System.out.println(entry.getKey() + ": similarity=" + String.format("%.2f", simPercent) + "%, missing=" + missing);
        }
    }

    // === Завдання 11 ===
    public static boolean hasAccess(Set<String> userPerms, Set<String> requiredPerms) {
        return userPerms.containsAll(requiredPerms);
    }

    public static Set<String> getMissingPermissions(Set<String> userPerms, Set<String> requiredPerms) {
        return SetMathUtils.difference(requiredPerms, userPerms);
    }

    public static void task11() {
        Set<String> userPerms = Set.of("READ", "WRITE", "EXPORT");
        Set<String> fullReq = Set.of("READ", "WRITE");
        Set<String> partialReq = Set.of("READ", "ADMIN", "DELETE");
        Set<String> emptyReq = Set.of();

        System.out.println("Full access: " + hasAccess(userPerms, fullReq) + ", missing: " + getMissingPermissions(userPerms, fullReq));
        System.out.println("Partial access: " + hasAccess(userPerms, partialReq) + ", missing: " + getMissingPermissions(userPerms, partialReq));
        System.out.println("Empty req access: " + hasAccess(userPerms, emptyReq) + ", missing: " + getMissingPermissions(userPerms, emptyReq));
    }

    // === Завдання 12 ===
    public static void task12() {
        Set<BrokenPoint2D> brokenSet = new HashSet<>();
        brokenSet.add(new BrokenPoint2D(0, 0));
        brokenSet.add(new BrokenPoint2D(3, 4));
        brokenSet.add(new BrokenPoint2D(0, 0));
        brokenSet.add(new BrokenPoint2D(3, 4));

        Set<ValidPoint2D> validSet = new HashSet<>();
        validSet.add(new ValidPoint2D(0, 0));
        validSet.add(new ValidPoint2D(3, 4));
        validSet.add(new ValidPoint2D(0, 0));
        validSet.add(new ValidPoint2D(3, 4));

        System.out.println("BrokenPoint2D set size: " + brokenSet.size());
        System.out.println("ValidPoint2D set size: " + validSet.size());
        System.out.println("ValidPoint2D contains (3,4): " + validSet.contains(new ValidPoint2D(3, 4)));
    }

    // === Завдання 13 ===
    public static void task13() {
        Set<StudentRecord> students = new HashSet<>();
        System.out.println(students.add(new StudentRecord("ST-01", "Ivan Petrenko", 88.5)));
        System.out.println(students.add(new StudentRecord("ST-02", "Oksana Koval", 94.0)));
        System.out.println(students.add(new StudentRecord("ST-03", "Dmytro Bondar", 79.2)));
        System.out.println(students.add(new StudentRecord("ST-04", "Sofia Melnyk", 91.5)));
        System.out.println(students.add(new StudentRecord("ST-02", "Oksana Koval", 99.0)));
        System.out.println("Students count: " + students.size() + " -> " + students);
    }

    // === Завдання 14 ===
    public static void task14() {
        Set<MutableTag> tags = new HashSet<>();
        MutableTag t = new MutableTag("java");
        tags.add(t);
        System.out.println("Initial contains: " + tags.contains(t) + ", size: " + tags.size());

        t.setLabel("kotlin");
        System.out.println("After mutation contains: " + tags.contains(t));
        System.out.println("After mutation remove: " + tags.remove(t));
        System.out.println("After failed remove size: " + tags.size());

        tags.clear();
        tags.add(t);
        tags.remove(t);
        t.setLabel("scala");
        tags.add(t);
        System.out.println("Safe update result: " + tags);
    }

    // === Завдання 15 ===
    public static void task15() {
        List<ServerNode> nodes = List.of(
                new ServerNode("eu-central-1", 42, 65.0),
                new ServerNode("us-east-1", 110, 40.5),
                new ServerNode("eu-west-2", 42, 82.0),
                new ServerNode("ap-south-1", 180, 25.0)
        );

        TreeSet<ServerNode> byPing = new TreeSet<>(nodes);
        TreeSet<ServerNode> byCpuDesc = new TreeSet<>(
                Comparator.comparingDouble(ServerNode::getCpuLoad).reversed()
                        .thenComparing(ServerNode::getHostName)
        );
        byCpuDesc.addAll(nodes);

        System.out.println("By ping: " + byPing);
        System.out.println("By CPU desc: " + byCpuDesc);
    }

    // === Завдання 16 ===
    public static void task16() {
        IntVector2D[] rawVectors = {
                new IntVector2D(1, 0),
                new IntVector2D(0, 1),
                new IntVector2D(1, 0),
                new IntVector2D(2, 3),
                new IntVector2D(-3, 2),
                new IntVector2D(0, 0),
                new IntVector2D(0, -1)
        };
        Set<IntVector2D> uniqueVectors = new LinkedHashSet<>(Arrays.asList(rawVectors));
        List<IntVector2D> list = new ArrayList<>(uniqueVectors);

        for (int i = 0; i < list.size(); i++) {
            IntVector2D u = list.get(i);
            if (u.isZero()) continue;
            for (int j = i + 1; j < list.size(); j++) {
                IntVector2D v = list.get(j);
                if (v.isZero()) continue;
                if (u.dotProduct(v) == 0) {
                    System.out.println("Orthogonal pair: " + u + " and " + v);
                }
            }
        }
    }

    // === Завдання 17 ===
    public static <T> void printViaIterator(Iterable<T> collection, String title) {
        System.out.println("--- " + title + " ---");
        Iterator<T> it = collection.iterator();
        int idx = 1;
        while (it.hasNext()) {
            System.out.println(idx++ + ". " + it.next());
        }
    }

    public static void task17() {
        List<String> planetsList = List.of("Mercury", "Venus", "Earth", "Mars");
        Set<String> planetsHash = new HashSet<>(planetsList);
        Set<String> planetsLinked = new LinkedHashSet<>(planetsList);
        Set<String> planetsTree = new TreeSet<>(planetsList);

        printViaIterator(planetsList, "ArrayList");
        printViaIterator(planetsHash, "HashSet");
        printViaIterator(planetsLinked, "LinkedHashSet");
        printViaIterator(planetsTree, "TreeSet");
    }

    // === Завдання 18 ===
    public static void task18() {
        List<Integer> numbers = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        try {
            for (Integer n : numbers) {
                if (n % 2 != 0) {
                    numbers.remove(n);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Caught ConcurrentModificationException during for-each removal");
        }

        List<Integer> safeCopy = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        Iterator<Integer> it = safeCopy.iterator();
        while (it.hasNext()) {
            Integer val = it.next();
            if (val % 2 != 0) {
                it.remove();
            }
        }
        System.out.println("Even numbers after Iterator.remove(): " + safeCopy);
    }

    // === Завдання 19 ===
    public static int purgeExpiredSessions(Set<UserSession> sessions, int maxIdleMinutes) {
        int removed = 0;
        Iterator<UserSession> it = sessions.iterator();
        while (it.hasNext()) {
            UserSession s = it.next();
            if (s.getIdleMinutes() > maxIdleMinutes) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public static void task19() {
        Set<UserSession> activeSessions = new HashSet<>(List.of(
                new UserSession("tok-1", 2),
                new UserSession("tok-2", 15),
                new UserSession("tok-3", 45),
                new UserSession("tok-4", 65),
                new UserSession("tok-5", 90),
                new UserSession("tok-6", 120),
                new UserSession("tok-7", 10)
        ));
        int purged = purgeExpiredSessions(activeSessions, 60);
        System.out.println("Purged sessions: " + purged + ", Remaining: " + activeSessions);
    }

    // === Завдання 20 ===
    public static void task20() {
        List<String> stations = new ArrayList<>(List.of("Вокзальна", "Університет", "Театральна", "Хрещатик", "Арсенальна"));
        ListIterator<String> lit = stations.listIterator();
        System.out.println("Forward:");
        while (lit.hasNext()) {
            String station = lit.next();
            System.out.println("index=" + lit.previousIndex() + " -> " + station);
        }
        System.out.println("Backward:");
        while (lit.hasPrevious()) {
            String station = lit.previous();
            System.out.println("index=" + lit.nextIndex() + " -> " + station);
        }
    }

    // === Завдання 21 ===
    public static void task21() {
        List<String> commands = new ArrayList<>(List.of("START", "LOAD", "ERROR_TEMP", "PROCESS", "STOP"));
        ListIterator<String> lit = commands.listIterator();
        while (lit.hasNext()) {
            String cmd = lit.next();
            if ("ERROR_TEMP".equals(cmd)) {
                lit.set("RETRY");
            } else if ("LOAD".equals(cmd)) {
                lit.add("VALIDATE");
            }
        }
        System.out.println("Updated commands: " + commands);
    }

    // === Завдання 22 ===
    public static int cleanWithIterator(List<Double> data) {
        int removed = 0;
        Iterator<Double> it = data.iterator();
        while (it.hasNext()) {
            Double v = it.next();
            if (v == null || Double.isNaN(v) || v < 0.0 || v > 100.0) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public static void cleanWithRemoveIf(List<Double> data) {
        data.removeIf(v -> v == null || Double.isNaN(v) || v < 0.0 || v > 100.0);
    }

    public static void task22() {
        List<Double> initial = List.of(20.5, -3.0, 55.0, Double.NaN, 105.0, 12.0, 88.5, -0.1, 44.0, 150.0, 30.0, 70.0);
        List<Double> listA = new ArrayList<>(initial);
        List<Double> listB = new ArrayList<>(initial);

        int removedCount = cleanWithIterator(listA);
        cleanWithRemoveIf(listB);

        double sum = 0.0;
        for (double v : listA) {
            sum += v;
        }
        double avg = listA.isEmpty() ? 0.0 : sum / listA.size();

        System.out.println("Removed outliers: " + removedCount);
        System.out.println("Lists equal: " + listA.equals(listB));
        System.out.println("Average valid reading: " + String.format("%.2f", avg));
    }

    // === Завдання 23 ===
    public static int removeDuplicatesInPlace(List<String> list) {
        Set<String> seen = new HashSet<>();
        int removed = 0;
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String item = it.next();
            if (!seen.add(item)) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public static void task23() {
        List<String> tags = new ArrayList<>(List.of("oop", "java", "set", "java", "iterator", "oop", "list", "set"));
        int removed = removeDuplicatesInPlace(tags);
        System.out.println("Removed duplicates: " + removed + ", Result: " + tags);
    }

    // === Завдання 24 ===
    public static List<Integer> mergeSortedUnique(List<Integer> a, List<Integer> b) {
        List<Integer> merged = new ArrayList<>();
        Iterator<Integer> itA = a.iterator();
        Iterator<Integer> itB = b.iterator();

        Integer curA = itA.hasNext() ? itA.next() : null;
        Integer curB = itB.hasNext() ? itB.next() : null;
        Integer lastAdded = null;

        while (curA != null || curB != null) {
            Integer chosen;
            if (curA == null) {
                chosen = curB;
                curB = itB.hasNext() ? itB.next() : null;
            } else if (curB == null) {
                chosen = curA;
                curA = itA.hasNext() ? itA.next() : null;
            } else if (curA <= curB) {
                chosen = curA;
                curA = itA.hasNext() ? itA.next() : null;
            } else {
                chosen = curB;
                curB = itB.hasNext() ? itB.next() : null;
            }

            if (lastAdded == null || !lastAdded.equals(chosen)) {
                merged.add(chosen);
                lastAdded = chosen;
            }
        }
        return merged;
    }

    public static void task24() {
        List<Integer> a = List.of(1, 4, 7, 12, 20);
        List<Integer> b = List.of(2, 4, 9, 12, 15, 25);
        System.out.println("Merged: " + mergeSortedUnique(a, b));
    }

    // === Завдання 25 ===
    public static void task25() {
        ArithmeticProgression ap = new ArithmeticProgression(2.0, 3.0, 6);
        double loopSum = 0.0;
        for (double term : ap) {
            loopSum += term;
        }
        double formulaSum = ap.analyticalSum();
        System.out.println("Loop sum: " + loopSum + ", Analytical sum: " + formulaSum);
    }

    // === Завдання 26 ===
    public static void task26() {
        Playlist playlist = new Playlist();
        playlist.addSong(new Song("Track A", "Artist 1", 180));
        playlist.addSong(new Song("Track B", "Artist 2", 210));
        playlist.addSong(new Song("Track A", "Artist 1", 180));
        playlist.addSong(new Song("Track C", "Artist 3", 150));

        int totalSec = 0;
        for (Song s : playlist) {
            totalSec += s.getDurationSec();
        }
        System.out.println("Total duration (sec): " + totalSec + ", Copy size: " + playlist.getTracksCopy().size());
    }

    // === Завдання 27 ===
    public static void task27() {
        List<AbstractShape> shapes = new ArrayList<>();
        shapes.add(new Circle("C1", 2.0));
        shapes.add(new Circle("C2", 5.0));
        shapes.add(new Rectangle("R1", 3.0, 4.0));
        shapes.add(new Rectangle("R2", 6.0, 5.0));
        shapes.add(new FixedStampSquare("S1", 3.0));
        shapes.add(new FixedStampSquare("S2", 5.0));

        Iterator<AbstractShape> it = shapes.iterator();
        while (it.hasNext()) {
            AbstractShape shape = it.next();
            if (shape.area() < 15.0) {
                it.remove();
            }
        }

        for (AbstractShape shape : shapes) {
            if (shape instanceof Scalable sc) {
                sc.scale(1.5);
            }
        }

        System.out.println("Shapes after filter and scale: " + shapes);
    }

    // === Завдання 28 ===
    public static void task28() {
        Set<FinancialAsset> portfolio = new HashSet<>();
        portfolio.add(new GovernmentBond("GOV1", 10_000.0, 4.2));
        portfolio.add(new GovernmentBond("GOV2", 15_000.0, 7.5));
        portfolio.add(new TechStock("NVDA", 20_000.0, 14.0));
        portfolio.add(new TechStock("NVDA", 50_000.0, 25.0));
        portfolio.add(new TechStock("INTC", 8_000.0, 3.1));

        Iterator<FinancialAsset> it = portfolio.iterator();
        while (it.hasNext()) {
            FinancialAsset asset = it.next();
            if (asset.annualYieldPercent() < 5.0) {
                it.remove();
            }
        }

        double totalProfit = 0.0;
        for (FinancialAsset asset : portfolio) {
            totalProfit += asset.calculateAnnualProfit();
        }
        System.out.println("Portfolio: " + portfolio + ", Total annual profit: " + String.format("%.2f", totalProfit));
    }

    // === Завдання 29 ===
    public static void task29() {
        PrimeNumberGenerator gen = new PrimeNumberGenerator(100);
        Set<Integer> primes = new HashSet<>();
        for (int p : gen) {
            System.out.print(p + " ");
            primes.add(p);
        }
        System.out.println();

        int target = 84;
        boolean foundGoldbach = false;
        for (int p1 : primes) {
            int p2 = target - p1;
            if (primes.contains(p2)) {
                System.out.println("Goldbach for " + target + ": " + p1 + " + " + p2);
                foundGoldbach = true;
                break;
            }
        }
        System.out.println("Goldbach found: " + foundGoldbach);
    }

    // === Завдання 30 ===
    public static void task30() {
        List<StudentRecord> students = List.of(
                new StudentRecord("S1", "A", 92.0),
                new StudentRecord("S2", "B", 85.0),
                new StudentRecord("S3", "C", 95.5)
        );
        FilteredIterator<StudentRecord> honorsIt = new FilteredIterator<>(
                students.iterator(),
                s -> s.getGpa() >= 90.0
        );
        while (honorsIt.hasNext()) {
            System.out.println("Honor student: " + honorsIt.next());
        }

        Set<Integer> nums = Set.of(7, 14, 15, 21, 22, 28, 30);
        FilteredIterator<Integer> divBy7It = new FilteredIterator<>(
                nums.iterator(),
                n -> n % 7 == 0
        );
        while (divBy7It.hasNext()) {
            System.out.println("Divisible by 7: " + divBy7It.next());
        }
    }

    // === Завдання 31 ===
    public static void task31() {
        List<Book> rawBooks = List.of(
                new Book("978-1", "Book A", 2022),
                new Book("978-2", "Book B", 2010),
                new Book("978-1", "Book A Duplicate", 2022),
                new Book("978-3", "Book C", 2018),
                new Book("978-4", "Book D", 2012)
        );
        Set<Book> uniqueBooks = new HashSet<>(rawBooks);
        TreeSet<Book> sortedBooks = new TreeSet<>(
                Comparator.comparingInt(Book::getYear).reversed()
                        .thenComparing(Book::getTitle)
        );
        sortedBooks.addAll(uniqueBooks);

        Iterator<Book> it = sortedBooks.iterator();
        while (it.hasNext()) {
            Book b = it.next();
            if (b.getYear() < 2015) {
                it.remove();
            }
        }
        System.out.println("Books >= 2015: " + sortedBooks);
    }

    // === Завдання 32 ===
    public static void task32() {
        SmartHomeHub hub = new SmartHomeHub();
        hub.addSensor(new TempSensor("T-1", true));
        hub.addSensor(new MotionSensor("M-1", false));
        hub.addSensor(new SmokeSensor("S-1", true));
        hub.addSensor(new TempSensor("T-2", false));

        int removed = hub.removeOfflineSensors();
        System.out.println("Removed offline sensors: " + removed);
        hub.calibrateAllSupported();
    }

    // === Завдання 33 ===
    public static Set<String> mutualFriends(Set<String> u1, Set<String> u2) {
        return SetMathUtils.intersection(u1, u2);
    }

    public static Set<String> suggestedFriends(String user, Set<String> myFriends, Set<String> friendOfFriendSet) {
        Set<String> suggestions = SetMathUtils.difference(friendOfFriendSet, myFriends);
        suggestions.remove(user);
        return suggestions;
    }

    public static int uniqueNetworkSize(List<Set<String>> allGroups) {
        Set<String> all = new HashSet<>();
        for (Set<String> group : allGroups) {
            all.addAll(group);
        }
        return all.size();
    }

    public static void task33() {
        Map<String, Set<String>> graph = new HashMap<>();
        graph.put("Alex", new HashSet<>(Set.of("Maria", "Bohdan")));
        graph.put("Maria", new HashSet<>(Set.of("Alex", "Bohdan", "Olena")));
        graph.put("Bohdan", new HashSet<>(Set.of("Alex", "Maria", "Olena", "Taras")));
        graph.put("Olena", new HashSet<>(Set.of("Maria", "Bohdan")));

        System.out.println("Mutual Alex & Maria: " + mutualFriends(graph.get("Alex"), graph.get("Maria")));

        Set<String> fof = new HashSet<>();
        for (String friend : graph.get("Alex")) {
            Set<String> theirFriends = graph.get(friend);
            if (theirFriends != null) {
                fof.addAll(theirFriends);
            }
        }
        Set<String> suggestions = suggestedFriends("Alex", graph.get("Alex"), fof);
        System.out.println("Suggested for Alex: " + suggestions);
        System.out.println("Unique network size: " + uniqueNetworkSize(new ArrayList<>(graph.values())));
    }

    // === Завдання 34 ===
    public static void task34() {
        int[][] matrix = {
                {5, 0, 12, 8, 5},
                {3, 9, 0, 12, 7},
                {14, 2, 6, 4, 0},
                {8, 11, 5, 0, 12}
        };

        TreeSet<Integer> allUniqueSorted = new TreeSet<>();
        Set<Integer> firstRowSet = new HashSet<>();
        Set<Integer> lastRowSet = new HashSet<>();
        List<String> zeroCoords = new ArrayList<>();

        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                int val = matrix[r][c];
                allUniqueSorted.add(val);
                if (r == 0) {
                    firstRowSet.add(val);
                }
                if (r == matrix.length - 1) {
                    lastRowSet.add(val);
                }
                if (val == 0) {
                    zeroCoords.add("(" + r + "," + c + ")");
                }
            }
        }

        Set<Integer> commonFirstLast = SetMathUtils.intersection(firstRowSet, lastRowSet);
        ListIterator<String> lit = zeroCoords.listIterator();
        while (lit.hasNext()) {
            String raw = lit.next().replace("(", "").replace(")", "");
            String[] parts = raw.split(",");
            lit.set("[row=" + parts[0] + ", col=" + parts[1] + "]");
        }

        System.out.println("Sorted unique elements: " + allUniqueSorted);
        System.out.println("Common in first & last row: " + commonFirstLast);
        System.out.println("Zero coordinates: " + zeroCoords);
    }

    // === Завдання 35 ===
    public static void task35() {
        Set<String> blacklistedDomains = Set.of("spam-zone.biz", "phish-mail.ru");
        List<EmailMessage> inbox = new ArrayList<>(List.of(
                new EmailMessage("M-1", "university.edu", "Schedule", 0.05),
                new EmailMessage("M-2", "spam-zone.biz", "Win prize", 0.4),
                new EmailMessage("M-3", "work.org", "Urgent offer", 0.92),
                new EmailMessage("M-1", "university.edu", "Schedule dup", 0.05),
                new EmailMessage("M-4", "phish-mail.ru", "Verify account", 0.85),
                new EmailMessage("M-5", "cloud.io", "Invoice", 0.12)
        ));

        Set<String> seenIds = new HashSet<>();
        int blacklistedCount = 0;
        int spamScoreCount = 0;
        int duplicateCount = 0;

        Iterator<EmailMessage> it = inbox.iterator();
        while (it.hasNext()) {
            EmailMessage msg = it.next();
            if (!seenIds.add(msg.getId())) {
                it.remove();
                duplicateCount++;
            } else if (blacklistedDomains.contains(msg.getSenderDomain())) {
                it.remove();
                blacklistedCount++;
            } else if (msg.getSpamScore() >= 0.8) {
                it.remove();
                spamScoreCount++;
            }
        }

        System.out.println("Delivered: " + inbox.size() + ", Blacklisted: " + blacklistedCount + ", SpamScore: " + spamScoreCount + ", Duplicates: " + duplicateCount);
    }

    // === Завдання 36 ===
    public static void task36() {
        TreeSet<Interval> set = new TreeSet<>(List.of(
                new Interval(1, 4),
                new Interval(2, 6),
                new Interval(8, 10),
                new Interval(9, 12),
                new Interval(1, 4),
                new Interval(15, 17),
                new Interval(16, 18)
        ));

        List<Interval> merged = new ArrayList<>();
        Iterator<Interval> it = set.iterator();
        if (it.hasNext()) {
            Interval current = it.next();
            double curStart = current.getStart();
            double curEnd = current.getEnd();

            while (it.hasNext()) {
                Interval next = it.next();
                if (next.getStart() <= curEnd) {
                    curEnd = Math.max(curEnd, next.getEnd());
                } else {
                    merged.add(new Interval(curStart, curEnd));
                    curStart = next.getStart();
                    curEnd = next.getEnd();
                }
            }
            merged.add(new Interval(curStart, curEnd));
        }

        double totalLength = 0.0;
        for (Interval iv : merged) {
            totalLength += iv.length();
        }
        System.out.println("Merged intervals: " + merged + ", Total length: " + totalLength);
    }

    // === Завдання 37 ===
    public static void task37() {
        Set<AbstractFlight> schedule = new LinkedHashSet<>(List.of(
                new DomesticFlight("UA-101", 20, "Lviv"),
                new InternationalCharterFlight("CH-202", 210, "Germany"),
                new InternationalCharterFlight("CH-303", 45, "Poland"),
                new InternationalCharterFlight("CH-404", 15, "Poland"),
                new DomesticFlight("UA-505", 190, "Odesa")
        ));

        Iterator<AbstractFlight> it = schedule.iterator();
        while (it.hasNext()) {
            AbstractFlight f = it.next();
            if (f.getDelayMinutes() > 180) {
                it.remove();
            }
        }

        Set<String> countries = new TreeSet<>();
        for (AbstractFlight f : schedule) {
            if (f instanceof InternationalFlight intl) {
                countries.add(intl.getDestinationCountry());
            }
        }
        System.out.println("Active flights: " + schedule + ", Countries: " + countries);
    }

    // === Завдання 38 ===
    public static void task38() {
        Set<String> binancePairs = Set.of("BTC/USDT", "ETH/USDT", "SOL/USDT", "XRP/USDT");
        Set<String> krakenPairs = Set.of("BTC/USDT", "ETH/USDT", "ADA/USDT", "DOT/USDT");

        Set<String> arbitragePairs = SetMathUtils.intersection(binancePairs, krakenPairs);
        Set<String> exclusivePairs = SetMathUtils.symmetricDifference(binancePairs, krakenPairs);

        List<TradeOrder> orders = new ArrayList<>(List.of(
                new TradeOrder("O-1", "BTC/USDT", 65000.0, 0.5),
                new TradeOrder("O-2", "SOL/USDT", 150.0, 10.0),
                new TradeOrder("O-3", "ETH/USDT", 3200.0, -1.0),
                new TradeOrder("O-4", "ETH/USDT", 3200.0, 2.0),
                new TradeOrder("O-5", "ADA/USDT", 0.6, 100.0)
        ));

        Iterator<TradeOrder> it = orders.iterator();
        while (it.hasNext()) {
            TradeOrder order = it.next();
            if (!arbitragePairs.contains(order.getPair()) || order.getVolume() <= 0.0) {
                it.remove();
            }
        }

        double totalLiquidity = 0.0;
        for (TradeOrder order : orders) {
            totalLiquidity += order.liquidity();
        }
        System.out.println("Arbitrage pairs: " + arbitragePairs + ", Exclusive: " + exclusivePairs);
        System.out.println("Valid orders: " + orders + ", Liquidity: " + totalLiquidity);
    }

    // === Завдання 39 ===
    public static void task39() {
        List<RpgHero> party = new ArrayList<>();
        party.add(new Warrior("Thorin", 35, true, 12));
        party.add(new Mage("Elara", 40, 8));
        party.add(new Ranger("Lyra", 30, true, 10, 5));

        for (int turn = 1; turn <= 3; turn++) {
            System.out.println("=== Turn " + turn + " ===");
            Iterator<RpgHero> it = party.iterator();
            while (it.hasNext()) {
                RpgHero hero = it.next();
                hero.addBuff("HASTE");
                hero.addBuff("HASTE");
                hero.takeTurnAction();

                if (hero instanceof Poisonable p && p.isPoisoned()) {
                    p.tickPoison();
                }
                if (hero instanceof Regenerating r && hero.getHp() > 0) {
                    r.healTurn();
                }

                if (hero.getHp() <= 0) {
                    System.out.println(hero.getName() + " has fallen!");
                    it.remove();
                } else {
                    System.out.println(hero);
                }
            }
        }
    }

    // === Завдання 40 ===
    public static void runFinalSummary() {
        List<StudentRecord> rawList = List.of(
                new StudentRecord("ID-1", "Anna", 91.0),
                new StudentRecord("ID-2", "Oleh", 84.0),
                new StudentRecord("ID-1", "Anna", 91.0),
                new StudentRecord("ID-3", "Ira", 96.0)
        );
        Set<StudentRecord> uniqueSet = new HashSet<>(rawList);
        Set<StudentRecord> highSet = Set.of(new StudentRecord("ID-3", "Ira", 96.0), new StudentRecord("ID-4", "Max", 89.0));

        Set<StudentRecord> unionSet = SetMathUtils.union(uniqueSet, highSet);
        Set<StudentRecord> interSet = SetMathUtils.intersection(uniqueSet, highSet);

        Iterator<StudentRecord> it = unionSet.iterator();
        while (it.hasNext()) {
            StudentRecord rec = it.next();
            if (rec.getGpa() < 90.0) {
                it.remove();
            }
        }

        double apTotal = 0.0;
        for (double val : new ArithmeticProgression(1.0, 2.0, 4)) {
            apTotal += val;
        }

        System.out.println("Union filtered (GPA>=90): " + unionSet);
        System.out.println("Intersection: " + interSet);
        System.out.println("Progression sum: " + apTotal);
    }
}
