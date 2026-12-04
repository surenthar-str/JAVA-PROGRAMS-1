public class Billing {

    static class Billing {
        static long toPaise(String rupees) {
            String[] parts = rupees.split("\\.");
            long wholeRupees = Long.parseLong(parts[0]);

            String decimal = parts.length > 1 ? parts[1] : "0";
            if (decimal.length() == 1) decimal += "0";
            if (decimal.length() > 2) {
                throw new IllegalArgumentException("Use at most two decimal places.");
            }

            long paise = Long.parseLong(decimal);
            return wholeRupees * 100 + paise;
        }

        static long applyDiscount(long paise, int percent) {
            return (paise * (100L - percent) + 50) / 100;
        }

        static long addGst(long paise, int rate) {
            return (paise * (100L + rate) + 50) / 100;
        }

        static String format(long paise) {
            return String.format("Rs. %d.%02d", paise / 100, Math.abs(paise % 100));
        }
    }

    public static void main(String[] args) {
        long first = Billing.toPaise("0.10");
        long second = Billing.toPaise("0.20");
        System.out.println("0.10 + 0.20 = " + Billing.format(first + second));

        long item1 = Billing.toPaise("199.99");
        long item2 = Billing.toPaise("250.00");
        long item3 = Billing.toPaise("100.50");

        long subtotal = item1 + item2 + item3;
        long discountedTotal = Billing.applyDiscount(subtotal, 12);
        long finalBill = Billing.addGst(discountedTotal, 18);

        System.out.println("Subtotal: " + Billing.format(subtotal));
        System.out.println("After 12% discount: " + Billing.format(discountedTotal));
        System.out.println("Final bill after 18% GST: " + Billing.format(finalBill));
    }
}
