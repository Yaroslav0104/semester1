package semester1.practice13;

import java.util.HashMap;

public class Task02CurrencyConverter {
    public static double convertToUah(HashMap<String, Double> rates, String currency, double amount) {
        if (!rates.containsKey(currency)) {
            System.out.println("Попередження: валюту " + currency + " не знайдено");
            return 0.0;
        }
        return amount * rates.get(currency);
    }

    public static void main(String[] args) {
        HashMap<String, Double> currencyRates = new HashMap<>();
        currencyRates.put("USD", 41.2);
        currencyRates.put("EUR", 44.8);
        currencyRates.put("GBP", 52.1);

        System.out.println("100 USD у грн: " + convertToUah(currencyRates, "USD", 100));
        System.out.println("50 CAD у грн: " + convertToUah(currencyRates, "CAD", 50));
        System.out.println("PLN через getOrDefault: " + currencyRates.getOrDefault("PLN", 0.0));
        System.out.println("Чи є курс 44.8: " + currencyRates.containsValue(44.8));
    }
}
