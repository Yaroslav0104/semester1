package semester1.practice14;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class Task15MultithreadedEndpointCounter {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<String, Integer> endpointHits = new ConcurrentHashMap<>();
        String endpoint = "/api/orders";

        int threadCount = 4;
        int incrementsPerThread = 10_000;

        List<Thread> threads = new ArrayList<>();
        for (int t = 0; t < threadCount; t++) {
            Thread thread = new Thread(() -> {
                for (int i = 0; i < incrementsPerThread; i++) {
                    endpointHits.merge(endpoint, 1, Integer::sum);
                }
            });
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Кількість запитів до " + endpoint + ": " + endpointHits.get(endpoint));
    }
}
