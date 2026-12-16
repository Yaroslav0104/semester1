package semester1.practice13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Transaction {
    private String client;
    private double amount;

    public Transaction(String client, double amount) {
        this.client = client;
        this.amount = amount;
    }

    public String getClient() {
        return client;
    }

    public double getAmount() {
        return amount;
    }
}

public class Task28BankTransactions {
    public static void main(String[] args) {
        ArrayList<Transaction> txs = new ArrayList<>(List.of(
                new Transaction("Аліса", 1000.0),
                new Transaction("Богдан", 500.0),
                new Transaction("Аліса", -250.0),
                new Transaction("Віра", 1500.0),
                new Transaction("Богдан", 700.0),
                new Transaction("Аліса", 400.0),
                new Transaction("Віра", -300.0),
                new Transaction("Богдан", -200.0)
        ));

        HashMap<String, Double> finalBalances = new HashMap<>();
        HashMap<String, Integer> txCounts = new HashMap<>();

        for (Transaction tx : txs) {
            String client = tx.getClient();
            finalBalances.put(client, finalBalances.getOrDefault(client, 0.0) + tx.getAmount());
            txCounts.put(client, txCounts.getOrDefault(client, 0) + 1);
        }

        String richest = null;
        double maxBalance = Double.NEGATIVE_INFINITY;

        for (Map.Entry<String, Double> entry : finalBalances.entrySet()) {
            String client = entry.getKey();
            double bal = entry.getValue();
            int count = txCounts.getOrDefault(client, 0);
            System.out.println(client + ": баланс = " + bal + ", операцій = " + count);
            if (bal > maxBalance) {
                maxBalance = bal;
                richest = client;
            }
        }

        System.out.println("Найбільший баланс у клієнта: " + richest + " (" + maxBalance + ")");
    }
}
