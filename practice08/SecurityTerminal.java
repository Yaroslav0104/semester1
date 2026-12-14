package semester1.practice08;

public class SecurityTerminal {
    public final String generateAuthHash(String user) {
        return "AUTH-SHA-" + user.toUpperCase();
    }

    public String getWelcomeBanner(String user) {
        return "Welcome: " + user;
    }
}

class CustomTerminal extends SecurityTerminal {
    @Override
    public String getWelcomeBanner(String user) {
        return "Термінал активний. Підпис: " + generateAuthHash(user);
    }
}
