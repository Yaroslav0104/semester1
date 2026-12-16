package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task17GenericRepository {
    static class Repository<K, V> {
        private final Map<K, V> storage = new LinkedHashMap<>();

        public void save(K id, V entity) {
            if (id != null && entity != null) {
                storage.put(id, entity);
            }
        }

        public V findById(K id) {
            return storage.get(id);
        }

        public boolean deleteById(K id) {
            return storage.remove(id) != null;
        }

        public Map<K, V> findAllSnapshot() {
            return new LinkedHashMap<>(storage);
        }
    }

    public static void main(String[] args) {
        Repository<Integer, String> students = new Repository<>();
        students.save(1, "Олександр");
        students.save(2, "Марія");
        System.out.println("Студент #1: " + students.findById(1));
        students.deleteById(2);
        System.out.println("Знімок репозиторію студентів: " + students.findAllSnapshot());

        Repository<String, Double> rates = new Repository<>();
        rates.save("USD", 41.2);
        rates.save("EUR", 44.8);
        System.out.println("Курс USD: " + rates.findById("USD"));
    }
}
