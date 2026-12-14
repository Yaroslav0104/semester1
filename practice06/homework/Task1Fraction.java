package semester1.practice06.homework;

public class Task1Fraction {
    public static void main(String[] args) {
        System.out.println("=== КАЛЬКУЛЯТОР ЗВИЧАЙНИХ ДРОБІВ ===");

        Fraction fraction = new Fraction();
        fraction.setValues(8, 12);

        System.out.print("Дріб 1: ");
        fraction.printFraction();
        System.out.println();

        fraction.simplify();
        System.out.print("Після скорочення: ");
        fraction.printFraction();
        System.out.printf(" (десятковий вигляд: %.4f)\n\n", fraction.toDecimal());

        System.out.println("Додаємо дріб 3/4 до 2/3...");
        System.out.println("Формула: 2/3 + 3/4 = (2*4 + 3*3) / (3*4) = 17/12");

        fraction.add(3, 4);

        System.out.print("Результат додавання: ");
        fraction.printFraction();
        System.out.printf(" (десятковий вигляд: %.4f)\n", fraction.toDecimal());
        System.out.println("=====================================");
    }
}
