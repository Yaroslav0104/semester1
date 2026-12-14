package semester1.practice09;

public class CryptoVault {
    private final String walletAddress;
    private final String secretRecoveryPhrase;
    private double btcBalance;
    private boolean locked;

    public CryptoVault(String walletAddress, String secretRecoveryPhrase, double initialBalance) {
        this.walletAddress = walletAddress;
        this.secretRecoveryPhrase = secretRecoveryPhrase;
        this.btcBalance = Math.max(0.0, initialBalance);
        this.locked = true;
    }

    public boolean unlock(String phrase) {
        if (secretRecoveryPhrase != null && secretRecoveryPhrase.equals(phrase)) {
            this.locked = false;
            return true;
        }
        return false;
    }

    public void lock() {
        this.locked = true;
    }

    public boolean sendBtc(double amount, String destination) {
        if (!locked && amount > 0 && btcBalance >= amount && destination != null && !destination.isBlank()) {
            btcBalance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("CryptoVault{address='%s', locked=%b, balance=%.4f BTC}", walletAddress, locked, btcBalance);
    }
}
