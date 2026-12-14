package semester1.practice09;

public class PlasticCard {
    private final String cardNumber;
    private final String expiryDate;
    private boolean blocked;
    private final BankAccount linkedAccount;

    public PlasticCard(String cardNumber, String expiryDate, BankAccount linkedAccount) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.linkedAccount = linkedAccount;
        this.blocked = false;
    }

    public boolean payAtTerminal(double amount) {
        if (blocked || linkedAccount == null) return false;
        return linkedAccount.withdraw(amount);
    }

    @Override
    public String toString() {
        return String.format("Card[%s (%s), blocked=%b -> %s]", cardNumber, expiryDate, blocked, linkedAccount);
    }
}
