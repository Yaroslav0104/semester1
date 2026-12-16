package semester1.practice13;

import java.util.HashMap;

public class Task06CafeBonuses {
    public static void addPoints(HashMap<String, Integer> map, String client, int points) {
        if (points > 0) {
            map.put(client, map.getOrDefault(client, 0) + points);
        }
    }
    public static boolean spendPoints(HashMap<String, Integer> map, String client, int cost) {
        int current = map.getOrDefault(client, 0);
        if (cost <= 0 || current < cost) {
            return false;
        }
        map.put(client, current - cost);
        return true;
    }

    public static void main(String[] args) {
        HashMap<String, Integer> bonuses = new HashMap<>();
        addPoints(bonuses, "Олена", 50);
        addPoints(bonuses, "Олена", 30);
        System.out.println("Баланс Олени: " + bonuses.get("Олена"));

        boolean spentFail = spendPoints(bonuses, "Олена", 100);
        boolean spentOk = spendPoints(bonuses, "Олена", 40);
        System.out.println("Спроба списати 100: " + spentFail);
        System.out.println("Списати 40: " + spentOk);
        System.out.println("Залишок балів Олени: " + bonuses.get("Олена"));
    }
}


