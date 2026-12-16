package semester1.practice13;

import java.util.HashMap;

public class Task05SimpleAuth {
    public static String login(HashMap<String, String> db, String user, String pass) {
        if (!db.containsKey(user)) {
            return "Користувача не знайдено";
        }
        if (db.get(user).equals(pass)) {
            return "Вхід успішний";
        }
        return "Невірний пароль";
    }

    public static void main(String[] args) {
        HashMap<String, String> credentials = new HashMap<>();
        credentials.put("admin", "admin123");
        credentials.put("yaroslav", "pass2026");
        credentials.put("anna", "qwerty");
        credentials.put("guest", "guest");

        System.out.println(login(credentials, "yaroslav", "pass2026"));
        System.out.println(login(credentials, "yaroslav", "wrong"));
        System.out.println(login(credentials, "nobody", "1234"));
    }
}
