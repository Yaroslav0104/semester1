package semester1.practice09;

public class HighSecuritySafe {
    private final int pinCode;
    private double storedCash;
    private int failedAttempts;
    private boolean permanentlyBlocked;

    public HighSecuritySafe(int pinCode, double initialCash) {
        this.pinCode = pinCode;
        this.storedCash = Math.max(0.0, initialCash);
        this.failedAttempts = 0;
        this.permanentlyBlocked = false;
    }

    private boolean checkAccess(int enteredPin) {
        if (permanentlyBlocked) return false;
        if (enteredPin != pinCode) {
            failedAttempts++;
            if (failedAttempts >= 3) permanentlyBlocked = true;
            return false;
        }
        failedAttempts = 0;
        return true;
    }

    public boolean putCash(int pin, double amount) {
        if (checkAccess(pin) && amount > 0) {
            storedCash += amount;
            return true;
        }
        return false;
    }

    public boolean takeCash(int pin, double amount) {
        if (checkAccess(pin) && amount > 0 && storedCash >= amount) {
            storedCash -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Safe{cash=%.2f, blocked=%b, failedAttempts=%d}", storedCash, permanentlyBlocked, failedAttempts);
    }
}
