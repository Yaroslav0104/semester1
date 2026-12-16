package semester1.practice13;

import java.util.HashMap;

public class Task01PhoneBook {
    public static void main(String[] args) {
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "+380501112233");
        phoneBook.put("Анна", "+380672223344");
        phoneBook.put("Максим", "+380633334455");
        phoneBook.put("Ірина", "+380994445566");

        System.out.println("Номер Анни: " + phoneBook.get("Анна"));
        System.out.println("Номер Тараса: " + phoneBook.get("Тарас"));

        phoneBook.put("Олег", "+380509998877");
        phoneBook.remove("Максим");

        System.out.println("Розмір телефонної книги: " + phoneBook.size());
        System.out.println("Вміст: " + phoneBook);
    }
}
