package semester1.practice05.homework;
import java.util.Scanner;

public class Task1DailySales {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] days = {"Понеділок", "Вівторок", "Середа", "Четвер", "П'ятниця", "Субота", "Неділя"};
        double[] sales = new double[7];
        System.out.println("=== ФІНАНСОВИЙ ЗВІТ КАВ'ЯРНІ ЗА ТИЖДЕНЬ ===");

        for (int i = 0; i < days.length; i++) {
            System.out.print("Введіть виторг за " + days[i] + " (грн): ");
            sales[i] = scanner.nextDouble();
            scanner.nextLine();
        }

        double totalSales = 0;
        double maxSales = sales[0];
        double minSales = sales[0];
        int maxIndex = 0;
        int minIndex = 0;

        for (int i = 0; i < sales.length; i++) {
            totalSales += sales[i];

            if (sales[i] > maxSales) {
                maxSales = sales[i];
                maxIndex = i;
            }

            if (sales[i] < minSales) {
                minSales = sales[i];
                minIndex = i;
            }
        }

        double averageSales = totalSales / sales.length;
        System.out.println("\n---------------- ПІДСУМКИ ----------------");
        System.out.printf("Загальний тижневий виторг: %.2f грн\n", totalSales);
        System.out.printf("Середній виторг на день:    %.2f грн\n", averageSales);
        System.out.printf("Найкращий день:            %s (%.2f грн)\n", days[maxIndex], maxSales);
        System.out.printf("Найгірший день:            %s (%.2f грн)\n", days[minIndex], minSales);

        System.out.println("\nДні з виторгом вище середнього:");
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > averageSales) {
                System.out.printf("- %s: %.2f грн\n", days[i], sales[i]);
            }
        }
        System.out.println("==========================================");

        scanner.close();
    }
}
