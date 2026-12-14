package semester1.practice09;

public class ParcelOrder {
        private final String orderId;
        private final double weightKg;
        private DeliveryAddress destination;
        private boolean shipped;

        public ParcelOrder(String orderId, double weightKg, DeliveryAddress destination) {
            this.orderId = orderId;
            this.weightKg = Math.max(0.1, weightKg);
            this.destination = destination;
            this.shipped = false;
        }

        public boolean changeDestination(DeliveryAddress newAddress) {
            if (!shipped && newAddress != null) {
                this.destination = newAddress;
                return true;
            }
            return false;
        }

        public void markAsShipped() { this.shipped = true; }

        @Override
        public String toString() {
            return String.format("Order[%s, %.1fкг, shipped=%b, dest='%s']", orderId, weightKg, shipped, destination);
        }
}
