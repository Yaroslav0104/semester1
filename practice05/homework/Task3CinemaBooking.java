package semester1.practice05.homework;
import java.util.Scanner;

public class Task3CinemaBooking {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] hall = new char[5][6];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                hall[i][j] = 'O';
            }
        }

        int choice = -1;
        final double TICKET_PRICE = 180.0;
        int totalSeats = 5 * 6;

        do {
            System.out.println("=== ТЕРМІНАЛ КІНОТЕАТРУ: ЗАЛ №1 ===");
            System.out.println("1 - Показати схему залу");
            System.out.println("2 - Забронювати квиток");
            System.out.println("3 - Фінансова каса залу");
            System.out.println("0 - Завершити роботу");
            System.out.print("Ваш вибір: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Помилка: введіть число від 0 до 3!\n");
                scanner.next();
                continue;
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                // Пункт 1: Виведення схеми залу
                System.out.println("\n      1  2  3  4  5  6");
                for (int i = 0; i < 5; i++) {
                    System.out.print("Р" + (i + 1) + ":  ");
                    for (int j = 0; j < 6; j++) {
                        System.out.print("[" + hall[i][j] + "]");
                    }
                    System.out.println();
                }
                System.out.println();

            } else if (choice == 2) {
                // Пункт 2: Бронювання місця
                System.out.print("Введіть номер ряду (1-5): ");
                int row = scanner.nextInt();
                System.out.print("Введіть номер місця (1-6): ");
                int seat = scanner.nextInt();

                if (row < 1 || row > 5 || seat < 1 || seat > 6) {
                    System.out.println("Помилка: некоректні координати ряду або місця!\n");
                } else {
                    int rIndex = row - 1;
                    int cIndex = seat - 1;

                    if (hall[rIndex][cIndex] == 'X') {
                        System.out.println("Місце вже куплене!\n");
                    } else {
                        hall[rIndex][cIndex] = 'X';
                        System.out.println("Місце [Ряд " + row + ", Місце " + seat + "] успішно заброньовано!\n");
                    }
                }

            } else if (choice == 3) {
                // Пункт 3: Звіт та каса
                int bookedCount = 0;
                int freeCount = 0;

                for (int i = 0; i < 5; i++) {
                    for (int j = 0; j < 6; j++) {
                        if (hall[i][j] == 'X') {
                            bookedCount++;
                        } else {
                            freeCount++;
                        }
                    }
                }

                double occupancy = ((double) bookedCount / totalSeats) * 100.0;
                double revenue = bookedCount * TICKET_PRICE;

                System.out.println("\n--- СТАТИСТИКА ЗАЛУ ---");
                System.out.println("Усього місць:       " + totalSeats);
                System.out.println("Зайнятих місць:     " + bookedCount);
                System.out.println("Вільних місць:      " + freeCount);
                System.out.printf("Заповненість залу:  %.2f%%\n", occupancy);
                System.out.printf("Загальна виручка:   %.2f грн\n", revenue);
                System.out.println("=======================\n");

            } else if (choice == 0) {
                System.out.println("Зміну завершено. До побачення!");
            } else {
                System.out.println("Невірний вибір. Спробуйте ще раз.\n");
            }

        } while (choice != 0);

        scanner.close();

    }
}
