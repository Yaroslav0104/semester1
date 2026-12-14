package semester1.practice09;

public class DeliveryAddress {
    private final String city;
    private final String street;
    private final int postOfficeNumber;

    public DeliveryAddress(String city, String street, int postOfficeNumber) {
        this.city = (city == null || city.isBlank()) ? "Невідомо" : city;
        this.street = (street == null || street.isBlank()) ? "Невідомо" : street;
        this.postOfficeNumber = Math.max(1, postOfficeNumber);
    }

    @Override
    public String toString() {
        return "м. " + city + ", вул. " + street + ", Відділення №" + postOfficeNumber;
    }
}
