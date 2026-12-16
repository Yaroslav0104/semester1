package semester1.practice13;

import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task10SafeIteratorRemoval {
    public static void main(String[] args) {
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("Кабель HDMI", 12);
        stock.put("Перехідник VGA", 0);
        stock.put("USB-хаб", 7);
        stock.put("Дисковод DVD", 0);
        stock.put("SSD 1TB", 4);
        stock.put("Вебкамера", 9);

        try {
            for (String key : stock.keySet()) {
                if (stock.get(key) <= 0) {
                    stock.remove(key);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Спіймано ConcurrentModificationException при видаленні у for-each");
        }

        var it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() <= 0) {
                it.remove();
            }
        }

        System.out.println("Склад після безпечного видалення: " + stock);
    }
}
