public class ParkingLot {

    static class Vehicle {
        String plate;
        String type;
        String ownerName;

        Vehicle(String plate) {
            this(plate, "Car", "Unknown");
        }

        Vehicle(String plate, String type) {
            this(plate, type, "Unknown");
        }

        Vehicle(String plate, String type, String ownerName) {
            this.plate = plate;
            this.type = type;
            this.ownerName = ownerName;
        }

        Vehicle(Vehicle other) {
            this(other.plate, other.type, other.ownerName);
        }
    }

    static class ParkingTicket {
        static final int VALET = 1;
        static final int COVERED = 2;
        static final int EV_CHARGING = 4;

        Vehicle vehicle;
        int extras;

        ParkingTicket(Vehicle vehicle, int extras) {
            this.vehicle = vehicle;
            this.extras = extras;
        }

        int hourlyRate() {
            return vehicle.type.equalsIgnoreCase("Car") ? 50 : 30;
        }

        long extraFee() {
            long fee = 0;
            if ((extras & VALET) != 0) fee += 10000;       
            if ((extras & COVERED) != 0) fee += 5000;      
            if ((extras & EV_CHARGING) != 0) fee += 7500;  
            return fee;
        }

        long calculateFee(int hours) {
            return (long) hourlyRate() * hours * 100 + extraFee();
        }

        long calculateFee(long minutes) {
            long hours = (minutes + 59) / 60;
            return hours * hourlyRate() * 100 + extraFee();
        }

        long calculateFee(long entryTime, long exitTime) {
            if (exitTime < entryTime) {
                throw new IllegalArgumentException("Exit time is before entry time.");
            }
            long durationMinutes = (exitTime - entryTime) / 60000;
            return calculateFee(durationMinutes);
        }

        long calculateFee(String discountCode) {
            long amount = calculateFee(1);
            if ("STUDENT".equalsIgnoreCase(discountCode)) {
                amount = (amount * 90 + 50) / 100; 
            }
            return amount;
        }

        static String format(long paise) {
            return String.format("Rs. %d.%02d", paise / 100, paise % 100);
        }
    }

    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("TN01AB1234"),
            new Vehicle("TN02CD5678", "Bike"),
            new Vehicle("TN03EF9012", "Car", "Arun"),
            new Vehicle("TN04GH3456", "EV", "Bala"),
            new Vehicle(new Vehicle("TN05JK7890", "Car", "Divya"))
        };

        int[] extras = {
            0,
            ParkingTicket.VALET,
            ParkingTicket.COVERED,
            ParkingTicket.EV_CHARGING,
            ParkingTicket.VALET | ParkingTicket.COVERED
        };

        int[] hours = {1, 2, 3, 4, 5};

        for (int i = 0; i < vehicles.length; i++) {
            ParkingTicket ticket = new ParkingTicket(vehicles[i], extras[i]);
            System.out.println(vehicles[i].plate + " (" + vehicles[i].type + ")"
                    + " for " + hours[i] + " hour(s): "
                    + ParkingTicket.format(ticket.calculateFee(hours[i])));
        }

        ParkingTicket sample = new ParkingTicket(vehicles[0], 0);
        System.out.println("90 minutes: "
                + ParkingTicket.format(sample.calculateFee(90L)));
        System.out.println("Student discount: "
                + ParkingTicket.format(sample.calculateFee("STUDENT")));
    }
}
