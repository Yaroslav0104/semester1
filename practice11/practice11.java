package semester1.practice11;

import java.util.*;

public class practice11 {

    public static void main(String[] args) {

        System.out.println("[Завдання 1]");
        demonstrateWrapperTwins();

        System.out.println("\n[Завдання 2]");
        showCompilerUnderTheHood();

        System.out.println("\n[Завдання 3]");
        String[] rawInputs = {"120", "-45", "300", "abc", "1024", ""};
        List<Integer> parsedList = parseNumbersFromStrings(rawInputs);
        System.out.println("Успішно розпарсені об'єкти Integer: " + parsedList);

        System.out.println("\n[Завдання 4]");
        findMinAndMax(List.of(42, -17, 999, 0, -500, 128));

        System.out.println("\n[Завдання 5]");
        testIntegerPool();

        System.out.println("\n[Завдання 6]");
        task6SafeUnboxing();

        System.out.println("\n[Завдання 7]");
        List<Integer> digits = extractDigitsFromText("Server-04: CPU 85%, RAM 16GB");
        System.out.println("Витягнуті цифри з тексту: " + digits);
        demonstrateDoubleMethods();

        System.out.println("\n[Завдання 8]");
        convertNumberSystems(42);

        System.out.println("[Завдання 9]");
        task9ArrayVsArrayList();

        System.out.println("\n[Завдання 10]");
        List<Integer> capacities = traceArrayListCapacity(100);
        System.out.println("Історія ємностей при додаванні 100 елементів: " + capacities);

        System.out.println("\n[Завдання 11]");
        Object[] oldArr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        growArrayManually(oldArr);

        System.out.println("\n[Завдання 12]");
        task12AddAndInsert();

        System.out.println("\n[Завдання 13]");
        task13GetAndSet();

        System.out.println("\n[Завдання 14]");
        task14SimpleArrayListDemo();

        System.out.println("\n[Завдання 15]");
        task15CapacityManagement();

        System.out.println("\n[Завдання 16]");
        ArrayList<Integer> scores = new ArrayList<>(List.of(45, 88, 92, 59, 74, 100, 38, 65));
        ArrayList<Integer> passed = extractPassedScores(scores, 60);
        System.out.println("Всього студентів: " + scores.size() +
                ", відраховано: " + (scores.size() - passed.size()) +
                ", зараховані бали: " + passed);

        System.out.println("[Завдання 17]");
        task17RemoveOverloads();

        System.out.println("\n[Завдання 18]");
        task18SearchAndCount();

        System.out.println("\n[Завдання 19]");
        task19EmptySizeClear();

        System.out.println("\n[Завдання 20]");
        task20ToArrayConversion();

        System.out.println("\n[Завдання 21]");
        manageTaskList();

        System.out.println("\n[Завдання 22]");
        System.out.println("Унікальні числа: " + deduplicate(List.of(5, 12, 5, 8, 12, 20, 5)));
        System.out.println("Унікальні рядки: " + deduplicate(List.of("SQL", "Java", "SQL", "Git", "Java")));

        System.out.println("\n[Завдання 23]");
        task23IntersectionAndDifference();

        System.out.println("\n[Завдання 24]");
        List<String> statuses = new ArrayList<>(List.of("PENDING", "DONE", "PENDING", "ERROR", "PENDING"));
        int replacedCount = replaceAllValues(statuses, "PENDING", "IN_PROGRESS");
        System.out.println("Оновлений список: " + statuses + " (виконано замін: " + replacedCount + ")");

        System.out.println("[Завдання 25]");
        demonstrateTypeInference();

        System.out.println("\n[Завдання 26]");
        demonstrateVarDiamondDanger();

        System.out.println("\n[Завдання 27]");
        exploreCollectionHierarchy();

        System.out.println("\n[Завдання 28]");
        task28PolymorphicMethods();

        System.out.println("\n[Завдання 29]");
        task29ListImplementations();

        System.out.println("\n[Завдання 30]");
        task30BasicIterator();

        System.out.println("\n[Завдання 31]");
        task31ConcurrentModificationDemo();

        System.out.println("\n[Завдання 32]");
        task32IteratorAndListIterator();

        System.out.println("[Завдання 33]");
        List<Integer> evens = new ArrayList<>();
        List<Integer> odds = new ArrayList<>();
        splitEvenAndOdd(List.of(14, 7, 22, 35, 8, 91, 40, 3), evens, odds);

        System.out.println("\n[Завдання 34]");
        List<Integer> rangeList = new ArrayList<>(List.of(5, 12, 18, 25, 30, 42, 15, 60, 20, 9));
        int removedInRange = removeInRange(rangeList, 15, 30);
        System.out.println("Видалено елементів у діапазоні [15; 30]: " + removedInRange + ". Залишок: " + rangeList);

        System.out.println("\n[Завдання 35]");
        List<String> letters = new ArrayList<>(List.of("A", "B", "C", "D", "E"));
        reverseInPlace(letters);
        System.out.println("Розворот на місці (In-Place): " + letters);

        System.out.println("\n[Завдання 36]");
        String[] mergedArray = mergeUniqueToArray(
                List.of("Київ", "Львів", "Одеса"),
                List.of("Львів", "Харків", "Дніпро", "Київ")
        );
        System.out.println("Злитий масив унікальних елементів: " + Arrays.toString(mergedArray));

        System.out.println("\n[Завдання 37]");
        List<Integer> toRotate = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        rotateRight(toRotate, 2);
        System.out.println("Циклічний зсув праворуч на 2 позиції: " + toRotate);

        System.out.println("\n[Завдання 38]");
        task38ReceiptAnalyzer();

        System.out.println("\n[Завдання 39]");
        task39PerformanceBenchmark();

        System.out.println("\n[Завдання 40]");
        System.out.println("Усі 40 завдань успішно скомпільовано та виконано! Проєкт готовий до git commit та git push.");
    }

    public static void demonstrateWrapperTwins() {
        Byte b = Byte.valueOf((byte) 10);
        Short s = Short.valueOf((short) 500);
        Integer i = Integer.valueOf(42);
        Long l = Long.valueOf(100_000L);
        Float f = Float.valueOf(3.14f);
        Double d = Double.valueOf(2.71828);
        Character c = Character.valueOf('Я');
        Boolean bool = Boolean.valueOf(true);

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(i);

        Object[] wrappers = {b, s, i, l, f, d, c, bool};
        for (Object w : wrappers) {
            System.out.println("Значення: " + w + " -> Клас: " + w.getClass().getSimpleName());
        }
        System.out.println("Колекція ArrayList<Integer> успішно зберігає об'єкт: " + numbers);
    }

    public static void showCompilerUnderTheHood() {
        int a = 42;
        Integer boxedSugar = a;
        ArrayList<Integer> listSugar = new ArrayList<>();
        listSugar.add(100);
        int unboxedSugar = listSugar.get(0);

        Integer boxedExplicit = Integer.valueOf(a);
        ArrayList<Integer> listExplicit = new ArrayList<>();
        listExplicit.add(Integer.valueOf(100));
        int unboxedExplicit = listExplicit.get(0).intValue();

        Double dObj = Double.valueOf(3.14);
        double dPrim = dObj.doubleValue();

        Boolean bObj = Boolean.valueOf(true);
        boolean bPrim = bObj.booleanValue();

        System.out.println("Цукор: " + boxedSugar + ", unboxed=" + unboxedSugar +
                " | Під капотом: " + boxedExplicit + ", unboxed=" + unboxedExplicit);
        System.out.println("Double: " + dPrim + ", Boolean: " + bPrim);
    }

    public static List<Integer> parseNumbersFromStrings(String[] inputs) {
        List<Integer> result = new ArrayList<>();
        int sum = 0;

        for (String str : inputs) {
            try {
                int primitiveVal = Integer.parseInt(str);
                sum += primitiveVal;

                Integer wrapperVal = Integer.valueOf(str);
                result.add(wrapperVal);
            } catch (NumberFormatException e) {
                System.out.println("Попередження: рядок \"" + str + "\" не є коректним цілим числом (" + e.getClass().getSimpleName() + ")");
            }
        }
        System.out.println("Загальна сума (через parseInt): " + sum);
        return result;
    }

    public static void findMinAndMax(List<Integer> numbers) {
        System.out.println("Byte: [" + Byte.MIN_VALUE + "; " + Byte.MAX_VALUE + "]");
        System.out.println("Short: [" + Short.MIN_VALUE + "; " + Short.MAX_VALUE + "]");
        System.out.println("Integer: [" + Integer.MIN_VALUE + "; " + Integer.MAX_VALUE + "]");
        System.out.println("Long: [" + Long.MIN_VALUE + "; " + Long.MAX_VALUE + "]");

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int num : numbers) {
            if (num < min) min = num;
            if (num > max) max = num;
        }
        System.out.println("У списку " + numbers + " -> min = " + min + ", max = " + max);

        int overflow = Integer.MAX_VALUE + 1;
        System.out.println("Переповнення Integer.MAX_VALUE + 1 = " + overflow + " (дорівнює Integer.MIN_VALUE)");
        int current = Integer.MAX_VALUE;
        if (current <= Integer.MAX_VALUE - 1) {
            current += 1;
        } else {
            System.out.println("Захист спрацював: додавання 1 призведе до переповнення!");
        }
    }

    public static void testIntegerPool() {
        Integer a = 100;
        Integer b = 100;
        System.out.println("Для 100 (в межах [-128; 127]): a == b -> " + (a == b) + ", a.equals(b) -> " + a.equals(b));

        Integer x = 250;
        Integer y = 250;
        System.out.println("Для 250 (поза межами кешу):   x == y -> " + (x == y) + ", x.equals(y) -> " + x.equals(y));
        System.out.println("Пояснення: 250 не кешується в IntegerCache, тому створюються два різні об'єкти в Heap; == порівнює посилання, а .equals() — значення.");
    }

    public static void task6SafeUnboxing() {
        ArrayList<Integer> temperatures = new ArrayList<>();
        temperatures.add(18);
        temperatures.add(22);
        temperatures.add(null);
        temperatures.add(15);
        temperatures.add(null);
        temperatures.add(20);

        try {
            int t = temperatures.get(2);
            System.out.println(t);
        } catch (NullPointerException e) {
            System.out.println("Перехоплено NullPointerException при спробі розпакувати null!");
        }

        System.out.println("Безпечна сума температур (ігноруючи null): " + sumIgnoringNulls(temperatures));
    }

    public static int sumIgnoringNulls(List<Integer> list) {
        int sum = 0;
        for (Integer element : list) {
            if (element != null) {
                sum += element;
            }
        }
        return sum;
    }

    public static List<Integer> extractDigitsFromText(String text) {
        ArrayList<Integer> digits = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isDigit(ch)) {
                digits.add(Character.getNumericValue(ch));
            }
        }
        return digits;
    }

    public static void demonstrateDoubleMethods() {
        double temp = Double.parseDouble("36.6");
        Double price = Double.valueOf("99.95");
        double nanVal = 0.0 / 0.0;
        double infVal = 1.0 / 0.0;

        System.out.println("Double.parseDouble: " + temp + ", Double.valueOf: " + price);
        System.out.println("isNaN(0.0/0.0): " + Double.isNaN(nanVal) + ", isInfinite(1.0/0.0): " + Double.isInfinite(infVal));
    }

    public static void convertNumberSystems(int number) {
        System.out.println("Число " + number + " -> binary: " + Integer.toBinaryString(number) +
                ", octal: " + Integer.toOctalString(number) +
                ", hex: " + Integer.toHexString(number));

        int fromBin = Integer.parseInt("101010", 2);
        int fromHex = Integer.parseInt("FF", 16);
        System.out.println("Парсинг \"101010\" (base 2) = " + fromBin + ", \"FF\" (base 16) = " + fromHex);
    }

    public static void task9ArrayVsArrayList() {
        String[] fixedArray = new String[3];
        fixedArray[0] = "Київ";
        fixedArray[1] = "Львів";
        fixedArray[2] = "Одеса";

        try {
            fixedArray[3] = "Харків";
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Звичайний масив: помилка розширення -> " + e.getClass().getSimpleName());
        }

        ArrayList<String> dynamicList = new ArrayList<>(List.of("Київ", "Львів", "Одеса"));
        dynamicList.add("Харків");
        dynamicList.add("Дніпро");
        dynamicList.add(1, "Вінниця");
        dynamicList.remove(0);

        System.out.println("Фіксований масив: " + Arrays.toString(fixedArray));
        System.out.println("Динамічний ArrayList: " + dynamicList);
    }

    public static List<Integer> traceArrayListCapacity(int elementsCount) {
        List<Integer> capacityHistory = new ArrayList<>();
        int capacity = 0;

        for (int size = 1; size <= elementsCount; size++) {
            if (size == 1) {
                capacity = 10;
                capacityHistory.add(capacity);
                System.out.println("Елемент #" + size + ": виділено початкову ємність -> " + capacity);
            } else if (size > capacity) {
                int oldCapacity = capacity;
                capacity = oldCapacity + (oldCapacity >> 1);
                capacityHistory.add(capacity);
                System.out.println("Елемент #" + size + ": розширення масиву " + oldCapacity + " -> " + capacity);
            }
        }
        return capacityHistory;
    }

    public static Object[] growArrayManually(Object[] oldData) {
        int oldCapacity = oldData.length;
        int newCapacity = oldCapacity + (oldCapacity >> 1);
        Object[] newData = new Object[newCapacity];

        System.arraycopy(oldData, 0, newData, 0, oldCapacity);
        newData[10] = 11;

        System.out.println("Старий масив (len=" + oldData.length + "): " + Arrays.toString(oldData));
        System.out.println("Новий масив (len=" + newData.length + "):  " + Arrays.toString(newData));

        int insertIndex = 2;
        int currentSize = 11;
        System.arraycopy(newData, insertIndex, newData, insertIndex + 1, currentSize - insertIndex);
        newData[insertIndex] = 999;
        System.out.println("Після зсуву і вставки 999 на [2]: " + Arrays.toString(newData));

        return newData;
    }

    public static void task12AddAndInsert() {
        ArrayList<String> pipeline = new ArrayList<>();
        pipeline.add("Compile");
        pipeline.add("Package");
        pipeline.add("Deploy");
        System.out.println("Базовий pipeline (size=" + pipeline.size() + "): " + pipeline);

        pipeline.add(0, "Checkout Git");
        System.out.println("Після add(0, \"Checkout Git\") (size=" + pipeline.size() + "): " + pipeline);

        pipeline.add(2, "Run Unit Tests");
        System.out.println("Після add(2, \"Run Unit Tests\") (size=" + pipeline.size() + "): " + pipeline);
    }

    public static void task13GetAndSet() {
        ArrayList<Integer> speeds = new ArrayList<>(List.of(60, 85, 110, 95, 130));
        System.out.println("Перший: " + speeds.get(0) +
                ", центральний: " + speeds.get(speeds.size() / 2) +
                ", останній: " + speeds.get(speeds.size() - 1));

        for (int i = 0; i < speeds.size(); i++) {
            if (speeds.get(i) > 100) {
                Integer oldSpeed = speeds.set(i, 100);
                System.out.println("Індекс [" + i + "]: перевищення " + oldSpeed + " км/год обмежено до 100");
            }
        }
        System.out.println("Швидкості після обмеження: " + speeds);
    }

    static class SimpleArrayList {
        private Object[] data = new Object[10];
        private int size = 0;

        public void add(Object element) {
            if (size == data.length) {
                int newCapacity = data.length + (data.length >> 1);
                Object[] newData = new Object[newCapacity];
                System.arraycopy(data, 0, newData, 0, size);
                data = newData;
            }
            data[size++] = element;
        }

        public Object get(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
            }
            return data[index];
        }

        public int size() {
            return size;
        }

        public int getCapacity() {
            return data.length;
        }
    }

    public static void task14SimpleArrayListDemo() {
        SimpleArrayList customList = new SimpleArrayList();
        for (int i = 1; i <= 12; i++) {
            customList.add("Item-" + i);
        }
        System.out.println("SimpleArrayList: size = " + customList.size() +
                ", capacity = " + customList.getCapacity() +
                ", елемент [11] = " + customList.get(11));
    }

    public static void task15CapacityManagement() {
        ArrayList<String> logs = new ArrayList<>(500);
        logs.add("Boot completed");
        logs.add("Database connected");
        logs.ensureCapacity(1000);
        logs.trimToSize();
        System.out.println("logs підготовлено з початковою ємністю 500 -> ensureCapacity(1000) -> trimToSize(), size = " + logs.size());
    }

    public static ArrayList<Integer> extractPassedScores(List<Integer> allScores, int minPassScore) {
        ArrayList<Integer> passed = new ArrayList<>();
        for (int i = 0; i < allScores.size(); i++) {
            Integer score = allScores.get(i);
            if (score >= minPassScore) {
                passed.add(score);
            }
        }
        return passed;
    }

    public static void task17RemoveOverloads() {
        ArrayList<Integer> numbers = new ArrayList<>(List.of(10, 20, 30, 1, 40, 2));
        System.out.println("Початковий список: " + numbers);

        numbers.remove(1);
        System.out.println("Після numbers.remove(1) [видалено індекс 1, тобто 20]: " + numbers);

        numbers.remove(Integer.valueOf(1));
        numbers.remove(Integer.valueOf(2));
        System.out.println("Після remove(Integer.valueOf(1)) та (2): " + numbers);
    }

    public static void task18SearchAndCount() {
        ArrayList<String> langs = new ArrayList<>(List.of("Java", "Python", "C++", "Java", "Kotlin", "Java"));
        System.out.println("contains(\"Kotlin\"): " + langs.contains("Kotlin"));
        System.out.println("contains(\"Rust\"):   " + langs.contains("Rust"));
        System.out.println("Перший індекс \"Java\": " + langs.indexOf("Java") +
                ", останній індекс \"Java\": " + langs.lastIndexOf("Java"));
        System.out.println("Кількість входжень \"Java\": " + countOccurrences(langs, "Java"));
    }

    public static int countOccurrences(List<String> list, String target) {
        int count = 0;
        for (String item : list) {
            if (Objects.equals(item, target)) {
                count++;
            }
        }
        return count;
    }

    public static void task19EmptySizeClear() {
        ArrayList<String> cart = new ArrayList<>();
        System.out.println("До покупок -> isEmpty: " + cart.isEmpty() + ", size: " + cart.size());

        cart.addAll(List.of("Ноутбук", "Миша", "Клавіатура", "Монітор"));
        System.out.println("У кошику   -> isEmpty: " + cart.isEmpty() + ", size: " + cart.size() + " -> " + cart);

        cart.clear();
        System.out.println("Після clear()-> isEmpty: " + cart.isEmpty() + ", size: " + cart.size());
    }

    public static void task20ToArrayConversion() {
        ArrayList<String> cities = new ArrayList<>(List.of("Київ", "Львів", "Одеса", "Харків", "Дніпро"));

        Object[] objArray = cities.toArray();
        String[] strArray = cities.toArray(new String[0]);

        System.out.println("Object[] length: " + objArray.length);
        System.out.println("String[]: " + Arrays.toString(strArray));

        ArrayList<String> restoredList = new ArrayList<>(Arrays.asList(strArray));
        restoredList.add("Полтава");
        System.out.println("Зворотно відновлений ArrayList: " + restoredList);
    }

    public static void manageTaskList() {
        ArrayList<String> tasks = new ArrayList<>();
        System.out.println("Старт менеджера задач. Порожній? " + tasks.isEmpty());

        tasks.add("Написати код");
        tasks.add("Протестувати");
        tasks.add("Оновити README");
        tasks.add("Зробити коміт");
        tasks.add("Відправити на GitHub");
        tasks.add(0, "ТЕРМІНОВО: Виправити баг");

        System.out.println("Задача [0]: " + tasks.get(0));
        tasks.set(1, "Написати чистий код на Java");
        System.out.println("Є задача 'Зробити коміт'? " + tasks.contains("Зробити коміт"));

        tasks.remove("Оновити README");
        tasks.remove(0);

        System.out.println("Фінальний size: " + tasks.size() + ", масив: " + Arrays.toString(tasks.toArray()));
        tasks.clear();
        System.out.println("Після очищення size: " + tasks.size());
    }

    public static <T> ArrayList<T> deduplicate(List<T> source) {
        ArrayList<T> unique = new ArrayList<>();
        for (T item : source) {
            if (!unique.contains(item)) {
                unique.add(item);
            }
        }
        return unique;
    }

    public static void task23IntersectionAndDifference() {
        List<String> listA = List.of("Іваненко", "Петренко", "Сидоренко", "Коваленко");
        List<String> listB = List.of("Петренко", "Коваленко", "Бондаренко");

        System.out.println("Склали обидва іспити: " + getIntersection(listA, listB));
        System.out.println("Склали лише Java:     " + getDifference(listA, listB));
    }

    public static <T> List<T> getIntersection(List<T> first, List<T> second) {
        List<T> result = new ArrayList<>(first);
        result.retainAll(second);
        return result;
    }

    public static <T> List<T> getDifference(List<T> first, List<T> second) {
        List<T> result = new ArrayList<>(first);
        result.removeAll(second);
        return result;
    }

    public static int replaceAllValues(List<String> list, String oldValue, String newValue) {
        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            if (Objects.equals(list.get(i), oldValue)) {
                list.set(i, newValue);
                count++;
            }
        }
        return count;
    }

    public static void demonstrateTypeInference() {
        List<Integer> list1 = new ArrayList<>();
        var list2 = new ArrayList<Integer>();
        var names = new ArrayList<String>(List.of("Анна", "Богдан"));

        list1.add(10);
        list2.add(20);
        names.add("Вікторія");

        System.out.println("list1: " + list1 + ", list2: " + list2 + ", names: " + names);
    }

    public static void demonstrateVarDiamondDanger() {
        var unsafeList = new ArrayList<>();
        unsafeList.add(42);
        unsafeList.add("Java");
        unsafeList.add(true);

        try {
            for (Object obj : unsafeList) {
                Integer num = (Integer) obj;
                System.out.println("Прочитано число: " + num);
            }
        } catch (ClassCastException e) {
            System.out.println("Перехоплено ClassCastException: var + <> втратив тип до Object!");
        }

        var safeList = new ArrayList<Integer>();
        safeList.add(42);
        safeList.add(100);
        System.out.println("Безпечний safeList<Integer>: " + safeList);
    }

    public static void exploreCollectionHierarchy() {
        List<Object> samples = List.of(
                new ArrayList<String>(),
                new LinkedList<String>(),
                new Vector<String>(),
                new Stack<String>(),
                new HashSet<String>(),
                new ArrayDeque<String>()
        );

        for (Object col : samples) {
            String name = col.getClass().getSimpleName();
            boolean isIterable = col instanceof Iterable;
            boolean isCollection = col instanceof Collection;
            String branch = (col instanceof List) ? "List" :
                    (col instanceof Set) ? "Set" :
                            (col instanceof Queue) ? "Queue" : "Other";
            System.out.printf("%-12s -> Branch: %-5s | Collection: %b | Iterable: %b%n",
                    name, branch, isCollection, isIterable);
        }
    }

    public static void task28PolymorphicMethods() {
        ArrayList<String> al = new ArrayList<>(List.of("AL-1", "AL-2"));
        LinkedList<String> ll = new LinkedList<>(List.of("LL-1", "LL-2"));
        Vector<String> vec = new Vector<>(List.of("VEC-1", "VEC-2"));
        Stack<String> st = new Stack<>();
        st.push("ST-1");
        st.push("ST-2");

        List<List<String>> allLists = List.of(al, ll, vec, st);
        for (List<String> list : allLists) {
            System.out.print(list.getClass().getSimpleName() + ": ");
            printSummary(list);
            printElements(list);
            System.out.println(" -> Перший/Останній: " + getFirstAndLast(list));
        }
    }

    public static <E> void printElements(Iterable<E> iterable) {
        Iterator<E> it = iterable.iterator();
        System.out.print("[");
        while (it.hasNext()) {
            System.out.print(it.next() + (it.hasNext() ? ", " : ""));
        }
        System.out.print("]");
    }

    public static <E> void printSummary(Collection<E> collection) {
        System.out.print("size=" + collection.size() + ", isEmpty=" + collection.isEmpty() + " ");
    }

    public static <E> String getFirstAndLast(List<E> list) {
        if (list.isEmpty()) return "порожній";
        return list.get(0) + " / " + list.get(list.size() - 1);
    }

    public static void task29ListImplementations() {
        ArrayList<String> arrayList = new ArrayList<>(List.of("Елемент 0", "Елемент 1"));
        System.out.println("ArrayList get(1): " + arrayList.get(1));

        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.addFirst("Початок");
        linkedList.addLast("Кінець");
        System.out.println("LinkedList: " + linkedList);

        Vector<String> vector = new Vector<>();
        vector.addElement("Legacy-1");
        vector.addElement("Legacy-2");
        System.out.println("Vector elementAt(0): " + vector.elementAt(0));

        Stack<String> books = new Stack<>();
        books.push("Книга 1: Clean Code");
        books.push("Книга 2: Effective Java");
        books.push("Книга 3: Algorithms");
        System.out.println("Stack peek() (верхня): " + books.peek());
        System.out.print("Stack pop() порядок LIFO: ");
        while (!books.isEmpty()) {
            System.out.print("[" + books.pop() + "] ");
        }
        System.out.println();
    }

    public static void task30BasicIterator() {
        ArrayList<String> modules = new ArrayList<>(List.of("Core Java", "OOP", "Collections", "Streams", "Multithreading"));
        Iterator<String> it = modules.iterator();
        int totalChars = 0;

        System.out.print("Модулі курсу: ");
        while (it.hasNext()) {
            String module = it.next();
            totalChars += module.length();
            System.out.print(module + (it.hasNext() ? " | " : ""));
        }
        System.out.println("\nСумарна кількість символів у назвах: " + totalChars);
    }

    public static void task31ConcurrentModificationDemo() {
        ArrayList<Integer> data = new ArrayList<>(List.of(15, -3, 42, -10, 8, -1, 25));

        try {
            for (Integer x : data) {
                if (x < 0) {
                    data.remove(x);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Перехоплено ConcurrentModificationException: modCount списку змінився в обхід ітератора for-each!");
        }

        removeNegativesWithIterator(data);
        System.out.println("Список після безпечного видалення через Iterator: " + data);
    }

    public static void removeNegativesWithIterator(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() < 0) {
                it.remove();
            }
        }
    }

    public static void task32IteratorAndListIterator() {
        ArrayList<String> logs = new ArrayList<>(List.of("INFO: Start", "DEBUG: Init", "ERROR: Timeout", "DEBUG: Retry", "INFO: Done"));

        Iterator<String> it = logs.iterator();
        while (it.hasNext()) {
            if (it.next().startsWith("DEBUG:")) {
                it.remove();
            }
        }
        System.out.println("Після видалення DEBUG: " + logs);

        ListIterator<String> listIt = logs.listIterator();
        while (listIt.hasNext()) {
            String msg = listIt.next();
            if (msg.contains("ERROR")) {
                listIt.set("CRITICAL ERROR: Timeout");
            }
        }

        System.out.print("Зворотний обхід через ListIterator: ");
        while (listIt.hasPrevious()) {
            System.out.print("[" + listIt.previous() + "] ");
        }
        System.out.println();
    }

    public static void splitEvenAndOdd(List<Integer> source, List<Integer> evens, List<Integer> odds) {
        Iterator<Integer> it = source.iterator();
        while (it.hasNext()) {
            int n = it.next();
            if (n % 2 == 0) {
                evens.add(n);
            } else {
                odds.add(n);
            }
        }
        System.out.println("Парні   (size=" + evens.size() + "): " + evens + ", max = " + getMax(evens));
        System.out.println("Непарні (size=" + odds.size() + "): " + odds + ", max = " + getMax(odds));
    }

    private static int getMax(List<Integer> list) {
        int max = Integer.MIN_VALUE;
        for (int val : list) {
            if (val > max) max = val;
        }
        return max;
    }

    public static int removeInRange(List<Integer> list, int min, int max) {
        int removedCount = 0;
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int val = it.next();
            if (val >= min && val <= max) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }

    public static <T> void reverseInPlace(List<T> list) {
        int n = list.size();
        for (int i = 0; i < n / 2; i++) {
            T left = list.get(i);
            T right = list.get(n - 1 - i);
            list.set(i, right);
            list.set(n - 1 - i, left);
        }
    }

    public static String[] mergeUniqueToArray(List<String> first, List<String> second) {
        var merged = new ArrayList<String>();
        for (String item : first) {
            if (!merged.contains(item)) {
                merged.add(item);
            }
        }
        for (String item : second) {
            if (!merged.contains(item)) {
                merged.add(item);
            }
        }
        return merged.toArray(new String[0]);
    }

    public static <T> void rotateRight(List<T> list, int k) {
        if (list.isEmpty()) return;
        int steps = k % list.size();
        for (int i = 0; i < steps; i++) {
            T last = list.remove(list.size() - 1);
            list.add(0, last);
        }
    }

    public static void task38ReceiptAnalyzer() {
        List<String> receiptLines = List.of(
                "Хліб: 35",
                "Молоко: 48",
                "Помилка сканера: N/A",
                "Кава: 240",
                "Пакет: 5",
                "Сир: 185"
        );

        var prices = new ArrayList<Integer>();
        for (String line : receiptLines) {
            String[] parts = line.split(":");
            if (parts.length == 2) {
                try {
                    int price = Integer.parseInt(parts[1].trim());
                    prices.add(price);
                } catch (NumberFormatException e) {
                    System.out.println("Пропущено некоректний рядок чека: \"" + line + "\"");
                }
            }
        }

        Iterator<Integer> it = prices.iterator();
        while (it.hasNext()) {
            if (it.next() < 40) {
                it.remove();
            }
        }

        int total = 0;
        for (int p : prices) {
            total += p;
        }
        System.out.println("Товари від 40 грн: " + prices + " -> Підсумкова сума до сплати: " + total + " грн");
    }

    public static void task39PerformanceBenchmark() {
        int count = 20_000;
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        long startAlInsert = System.nanoTime();
        for (int i = 0; i < count; i++) {
            arrayList.add(0, i);
        }
        long timeAlInsert = (System.nanoTime() - startAlInsert) / 1_000_000;

        long startLlInsert = System.nanoTime();
        for (int i = 0; i < count; i++) {
            linkedList.add(0, i);
        }
        long timeLlInsert = (System.nanoTime() - startLlInsert) / 1_000_000;

        int mid = count / 2;
        long startAlGet = System.nanoTime();
        for (int i = 0; i < count; i++) {
            arrayList.get(mid);
        }
        long timeAlGet = (System.nanoTime() - startAlGet) / 1_000_000;

        long startLlGet = System.nanoTime();
        for (int i = 0; i < count; i++) {
            linkedList.get(mid);
        }
        long timeLlGet = (System.nanoTime() - startLlGet) / 1_000_000;

        System.out.println("Вставка " + count + " ел. на початок add(0, e): ArrayList = " + timeAlInsert + " мс | LinkedList = " + timeLlInsert + " мс");
        System.out.println("Читання " + count + " ел. із середини get(mid): ArrayList = " + timeAlGet + " мс | LinkedList = " + timeLlGet + " мс");
    }
}