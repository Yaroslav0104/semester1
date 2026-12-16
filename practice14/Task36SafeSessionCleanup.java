package semester1.practice14;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class Task36SafeSessionCleanup {
    public static void main(String[] args) {
        Map<String, Integer> activeSessions = new LinkedHashMap<>();
        activeSessions.put("sess-1", 5);
        activeSessions.put("sess-2", 45);
        activeSessions.put("sess-3", 12);
        activeSessions.put("sess-4", 90);
        activeSessions.put("sess-5", 28);
        activeSessions.put("sess-6", 31);

        try {
            for (String token : activeSessions.keySet()) {
                if (activeSessions.get(token) > 30) {
                    activeSessions.remove(token);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Спіймано ConcurrentModificationException при видаленні в for-each");
        }

        var it = activeSessions.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() > 30) {
                it.remove();
            }
        }

        System.out.println("Активні сесії після очищення: " + activeSessions);
    }
}
