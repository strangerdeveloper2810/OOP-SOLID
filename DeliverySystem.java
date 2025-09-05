public class DeliverySystem {

    // --- Interface: Giao hàng ---
    interface Delivery {
        void deliver(String item);
    }

    // --- Interface: Tracking GPS ---
    interface Tracking {
        void trackingGps();
    }

    // --- Abstract class: Chứa logic log chung ---
    abstract static class DeliveryLog {
        protected void log(String item, String type) {
            System.out.println("Delivered \"" + item + "\" using " + type);
        }
    }

    // --- Bike Delivery ---
    static class BikeDelivery extends DeliveryLog implements Delivery, Tracking {

        @Override
        public void deliver(String item) {
            log(item, "Bike");
        }

        @Override
        public void trackingGps() {
            System.out.println("Tracking bike delivery via GPS...");
        }
    }

    // --- Drone Delivery ---
    static class DroneDelivery extends DeliveryLog implements Delivery, Tracking {

        @Override
        public void deliver(String item) {
            log(item, "Drone");
        }

        @Override
        public void trackingGps() {
            System.out.println("Tracking drone via GPS...");
        }
    }

    // --- Car Delivery ---
    static class CarDelivery extends DeliveryLog implements Delivery, Tracking {

        @Override
        public void deliver(String item) {
            log(item, "Car");
        }

        @Override
        public void trackingGps() {
            System.out.println("Tracking car delivery via GPS...");
        }
    }

    // --- Human Courier ---
    static class HumanCourier extends DeliveryLog implements Delivery {

        @Override
        public void deliver(String item) {
            log(item, "Human Courier");
        }
    }

    // --- Main method để test ---
    public static void main(String[] args) {
        Delivery bike = new BikeDelivery();
        bike.deliver("Pizza");
        ((Tracking) bike).trackingGps();

        Delivery drone = new DroneDelivery();
        drone.deliver("Camera");
        ((Tracking) drone).trackingGps();

        Delivery human = new HumanCourier();
        human.deliver("Documents");
        // No tracking

        Delivery car = new CarDelivery();
        car.deliver("Furniture");
        ((Tracking) car).trackingGps();
    }
}
