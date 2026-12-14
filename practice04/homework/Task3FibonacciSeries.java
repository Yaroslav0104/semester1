package semester1.practice04.homework;
import java.util.Scanner;

public class Task3FibonacciSeries {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== ЧИСЛА ФІБОНАЧЧІ ТА ЗОЛОТИЙ ПЕРЕТИН ===");
        System.out.print("Скільки чисел згенерувати (N >= 3): ");
        int n = scanner.nextInt();
        scanner.nextLine();

        while (n < 3) {
            System.out.print("Помилка! N має бути не менше 3. Введіть знову: ");
            n = scanner.nextInt();
        }
        System.out.println();

        int f1 = 1;
        int f2 = 1;
        double lastRatio = 0.0;
        System.out.println("№ 1  | Число: " + f1);
        System.out.println("№ 2  | Число: " + f2);

        for (int i = 3; i <= n; i++) {
            int next = f1 + f2;
            double ratio = (double) next / f2;
            lastRatio = ratio;
            System.out.printf("№ %-2d | Число: %-10d | Відношення F(n)/F(n-1) = %.6f\n", i, next, ratio);
            f1 = f2;
            f2 = next;
        }

        System.out.println();
        System.out.printf("Підсумок: знайдено наближення Золотого перетину: %.6f\n", lastRatio);
        System.out.println("Еталонне значення:                             1.618034");
        System.out.println("=========================================");

        scanner.close();
    }
}
