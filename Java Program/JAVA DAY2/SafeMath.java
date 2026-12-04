public class SafeMath {

    static class SafeMath {
        static long add(int a, int b) {
            long result = (long) a + b;
            if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
                throw new ArithmeticException("Integer overflow while adding.");
            }
            return result;
        }

        static long multiply(int a, int b) {
            long result = (long) a * b;
            if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
                throw new ArithmeticException("Integer overflow while multiplying.");
            }
            return result;
        }

        static byte toByte(int value) {
            if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
                throw new ArithmeticException("Value cannot fit inside a byte: " + value);
            }
            return (byte) value;
        }
    }

    public static void main(String[] args) {
        try {
            System.out.println("Addition: "
                    + SafeMath.add(Integer.MAX_VALUE, 1));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("Multiplication: "
                    + SafeMath.multiply(100000, 100000));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("Byte value: " + SafeMath.toByte(200));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
