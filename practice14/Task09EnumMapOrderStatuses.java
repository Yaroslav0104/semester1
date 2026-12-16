package semester1.practice14;

import java.util.EnumMap;
import java.util.Map;

enum OrderStatus {
    NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED
}

public class Task09EnumMapOrderStatuses {
    public static void updateStats(EnumMap<OrderStatus, Integer> stats, OrderStatus[] statuses) {
        for (OrderStatus st : statuses) {
            stats.put(st, stats.getOrDefault(st, 0) + 1);
        }
    }

    public static void main(String[] args) {
        EnumMap<OrderStatus, Integer> statusStats = new EnumMap<>(OrderStatus.class);
        for (OrderStatus status : OrderStatus.values()) {
            statusStats.put(status, 0);
        }

        OrderStatus[] orders = {
                OrderStatus.NEW, OrderStatus.PROCESSING, OrderStatus.DELIVERED,
                OrderStatus.NEW, OrderStatus.SHIPPED, OrderStatus.DELIVERED,
                OrderStatus.CANCELLED, OrderStatus.PROCESSING, OrderStatus.DELIVERED,
                OrderStatus.NEW
        };

        updateStats(statusStats, orders);

        for (Map.Entry<OrderStatus, Integer> entry : statusStats.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
