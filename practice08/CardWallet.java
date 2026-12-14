package semester1.practice08;

public class CardWallet {
    private String cardNumber;
    private String pinCode;
    private double balance;

    public CardWallet(String cardNumber, String pinCode, double balance) {
        this.cardNumber = cardNumber;
        this.pinCode = pinCode;
        this.balance = Math.max(0.0, balance);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (this.pinCode != null && this.pinCode.equals(oldPin) && newPin != null && newPin.length() == 4) {
            this.pinCode = newPin;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String last4 = (cardNumber != null && cardNumber.length() >= 4)
                ? cardNumber.substring(cardNumber.length() - 4) : "0000";
        return String.format("CardWallet{card='**** **** **** %s', balance=%.2f UAH}", last4, balance);
    }
}
