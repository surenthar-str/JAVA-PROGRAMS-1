public class InitializationOrder {

    static class Vehicle {
        static {
            System.out.println("1. Vehicle static block");
        }

        {
            System.out.println("3. Vehicle instance block");
        }

        Vehicle(String name) {
            System.out.println("4. Vehicle constructor: " + name);
            describe();
        }

        void describe() {
            System.out.println("Vehicle description");
        }
    }

    static class Car extends Vehicle {
        static {
            System.out.println("2. Car static block");
        }

        int wheels = 4;

        {
            System.out.println("5. Car instance block");
        }

        Car() {
            this(4);
            System.out.println("7. Car no-arg constructor");
        }

        Car(int wheels) {
            super("Generic");
            this.wheels = wheels;
            System.out.println("6. Car constructor with wheels");
        }

        @Override
        void describe() {
            System.out.println("Car description; wheels = " + wheels);
        }
    }
    static class SafeVehicle {
        SafeVehicle() {
            System.out.println("SafeVehicle constructor");
        }

        void describe() {
            System.out.println("Vehicle description");
        }
    }

    static class SafeCar extends SafeVehicle {
        int wheels = 4;

        SafeCar() {
            System.out.println("SafeCar constructor");
        }

        @Override
        void describe() {
            System.out.println("Car has " + wheels + " wheels");
        }
    }

    public static void main(String[] args) {
        System.out.println("First Car object:");
        new Car();

        System.out.println("\nSecond Car object:");
        new Car();

        System.out.println("\nSafer version:");
        SafeCar safeCar = new SafeCar();
        safeCar.describe();
    }
}
