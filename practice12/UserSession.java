package semester1.practice12;

import java.util.Objects;

public class UserSession {
    private final String token;
    private final int idleMinutes;

    public UserSession(String token, int idleMinutes) {
        this.token = token;
        this.idleMinutes = idleMinutes;
    }

    public String getToken() {
        return token;
    }

    public int getIdleMinutes() {
        return idleMinutes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserSession other)) return false;
        return Objects.equals(token, other.token);
    }

    @Override
    public int hashCode() {
        return Objects.hash(token);
    }

    @Override
    public String toString() {
        return token + " (" + idleMinutes + " min)";
    }
}
