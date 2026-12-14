package semester1.practice02.homework;

public class Task1CurrencyExchange {
    public static void main(String[] args) {
        double usdAmount = 250.0;
        final double EXCHANGE_RATE = 41.25;
        final double COMMISSION_PERCENT = 1.5; // 1.5%
        double totalUah = usdAmount * EXCHANGE_RATE;
        double commissionUah = totalUah * (COMMISSION_PERCENT / 100.0);
        double clearUah = totalUah - commissionUah;
        long finalPayout = Math.round(clearUah);
        System.out.println("========================================");
        System.out.println("         БАНКІВСЬКИЙ ТЕРМІНАЛ           ");
        System.out.println("========================================");
        System.out.println("Сума валюти:            $" + usdAmount);
        System.out.println("Курс обміну:            " + EXCHANGE_RATE + " UAH");
        System.out.println("Сума в гривнях:         " + totalUah + " грн");
        System.out.println("Комісія банку (" + COMMISSION_PERCENT + "%):   " + commissionUah + " грн");
        System.out.println("----------------------------------------");
        System.out.println("До видачі (точна):      " + clearUah + " грн");
        System.out.println("До видачі (готівкою):   " + finalPayout + " грн");
        System.out.println("========================================");
    }
}
