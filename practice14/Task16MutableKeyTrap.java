package semester1.practice14;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Task16MutableKeyTrap {
    static class MutableKey {
        private String code;

        public MutableKey(String code) {
            this.code = code;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof MutableKey other)) return false;
            return Objects.equals(code, other.code);
        }

        @Override
        public int hashCode() {
            return Objects.hash(code);
        }
    }

    record ImmutableKey(String code) {
    }

    public static void main(String[] args) {
        Map<MutableKey, String> brokenMap = new HashMap<>();
        MutableKey key = new MutableKey("A1");
        brokenMap.put(key, "Важливий запис");

        key.setCode("B2");
        System.out.println("Пошук після зміни mutable-ключа: " + brokenMap.get(key));

        Map<ImmutableKey, String> safeMap = new HashMap<>();
        ImmutableKey safeKey = new ImmutableKey("A1");
        safeMap.put(safeKey, "Надійний запис");
        System.out.println("Пошук з immutable record-ключем: " + safeMap.get(new ImmutableKey("A1")));
    }
}
